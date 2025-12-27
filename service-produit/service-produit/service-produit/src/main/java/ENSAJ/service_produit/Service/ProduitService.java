package ENSAJ.service_produit.Service;

import ENSAJ.service_produit.DTO.ProduitRequest;
import ENSAJ.service_produit.Model.Produit;
import ENSAJ.service_produit.Repository.ProduitRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
//crée automatiquement une instance de Logger de la bibliothèque SLF4J(Simple Logging Facade for Java)
// dans votre classe. Cela signifie que vous n’avez pas besoin de déclarer et d’initialiser manuellement un Logger.
@Slf4j
public class ProduitService {
    private final ProduitRepository produitRepository;
    public void createProduit(ProduitRequest produitRequest){
        Produit produit= Produit.builder()
                .libelle(produitRequest.getLibelle())
                .prix(produitRequest.getPrix())
                .description(produitRequest.getDescription())
                .build();
        produitRepository.save(produit);
        log.info("le Produit {} est enregistré",produit.getId());
    }

    public void updateProduit(ProduitRequest produitRequest) {
        Produit produit = produitRepository.findById(produitRequest.getId())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        produit.setLibelle(produitRequest.getLibelle());
        produit.setDescription(produitRequest.getDescription());
        produit.setPrix(produitRequest.getPrix());

        produitRepository.save(produit);
        log.info("Produit {} mis à jour", produit.getId());
    }
}
