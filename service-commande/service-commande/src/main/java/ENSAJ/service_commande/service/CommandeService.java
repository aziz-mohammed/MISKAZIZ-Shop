package ENSAJ.service_commande.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import ENSAJ.service_commande.dto.ArticleLigneCommandeDto;
import ENSAJ.service_commande.dto.CatalogueReponse;
import ENSAJ.service_commande.dto.CommandeRequest;
import ENSAJ.service_commande.event.CommandeEtablieEvent;
import ENSAJ.service_commande.model.ArticleLigneCommande;
import ENSAJ.service_commande.model.Commande;
import ENSAJ.service_commande.repository.CommandeRepository;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final WebClient.Builder webClientBuilder;

    private final KafkaTemplate<String, CommandeEtablieEvent> kafkaTemplate; 

    public void établirCommande(CommandeRequest commandeRequest) {
        Commande commande = new Commande();
        commande.setNumCommande(UUID.randomUUID().toString());
        // mapping de articleLigneCommandeDto vers ArticleLigneCommande
        List<ArticleLigneCommande> articleLigneCommande = commandeRequest.getArticleLigneCommandeDtoList()
                .stream()
                .map(this::mapDto)
                .toList();
        commande.setArticleLigneCommande(articleLigneCommande);
        
        // Save user info
        commande.setNom(commandeRequest.getNom());
        commande.setPrenom(commandeRequest.getPrenom());
        commande.setEmail(commandeRequest.getEmail());

        // récupérer les articles de la ligne de commande

        List<String> skuCodes = commande.getArticleLigneCommande()
                .stream()
                .map(ArticleLigneCommande::getSkucode)
                .toList();

        // appeler le service catalogue pour vérifier l'existence de produit
        CatalogueReponse[] catalogueReponsesArray = webClientBuilder.build().get()
                .uri("http://service-catalogue/api/catalogue",
                        uriBuilder -> uriBuilder.queryParam("skuCode", skuCodes).build())
                .retrieve()
                .bodyToMono(CatalogueReponse[].class)
                .block();

        boolean tousProduitEnStock = Arrays.stream(catalogueReponsesArray).allMatch(CatalogueReponse::getEstEnStock);
        if (tousProduitEnStock) {
            commandeRepository.save(commande);
            
            // Decrement stock for each product
            commande.getArticleLigneCommande().forEach(article -> {
                try {
                    webClientBuilder.build().put()
                            .uri("http://service-catalogue/api/catalogue/" + article.getSkucode() + "/decrement/" + article.getQuantité())
                            .retrieve()
                            .toBodilessEntity()
                            .block();
                } catch (Exception e) {
                    // Log error but don't fail the order (in a real system, you might want to compensate)
                    System.err.println("Failed to decrement stock for " + article.getSkucode() + ": " + e.getMessage());
                }
            });

            CommandeEtablieEvent commandeEtablieEvent = new CommandeEtablieEvent(
                    commande.getNumCommande(),
                    commandeRequest.getNom(),
                    commandeRequest.getPrenom(),
                    commandeRequest.getEmail());
            kafkaTemplate.send("commande_etablie", commandeEtablieEvent);
        } else {
            throw new IllegalArgumentException("Produit n'existe pas en stocke ! :(");
        }
    }

    private ArticleLigneCommande mapDto(ArticleLigneCommandeDto articleLigneCommandeDto) {
        ArticleLigneCommande articleLigneCommande = new ArticleLigneCommande();
        articleLigneCommande.setId(articleLigneCommandeDto.getId());
        articleLigneCommande.setPrix(articleLigneCommandeDto.getPrix());

        articleLigneCommande.setSkucode(articleLigneCommandeDto.getSkucode());

        articleLigneCommande.setQuantité(articleLigneCommandeDto.getQuantité());
        return articleLigneCommande;
    }
}