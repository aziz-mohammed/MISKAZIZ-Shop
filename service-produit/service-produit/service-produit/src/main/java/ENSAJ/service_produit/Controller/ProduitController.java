package ENSAJ.service_produit.Controller;

import ENSAJ.service_produit.DTO.ProduitRequest;
import ENSAJ.service_produit.DTO.ProduitResponse;
import ENSAJ.service_produit.Model.Produit;
import ENSAJ.service_produit.Repository.ProduitRepository;
import ENSAJ.service_produit.Service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.reactive.function.client.WebClient;
import java.util.*;

@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
public class ProduitController {
    private final ProduitService produitService;
    private final ProduitRepository produitRepository;
    private final WebClient.Builder webClientBuilder;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createProduit(@RequestBody ProduitRequest produitRequest) {
        this.produitService.createProduit(produitRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProduitResponse> getAllProduit() {
        List<Produit> produits = this.produitRepository.findAll();
        
        // Extract SKU codes (using ID as SKU)
        List<String> skuCodes = produits.stream().map(Produit::getId).toList();

        // Call Service Catalogue
        // Response is array/list of CatalogueReponse objects (which have skuCode, quantity, inStock)
        // We need DTO for CatalogueReponse here or use a generic structure.
        // Let's create a local static inner class or Map for simplicity if possible, 
        // but CatalogueReponse DTO exists in other service. I'll define a simple record/class here or use Object.
        // Better: Use a small DTO class inside or assume structure. 
        // Service Catalogue endpoint: /api/catalogue?skuCode=... returns List<CatalogueReponse>
        
        // Map SKU -> Quantity
        Map<String, Integer> stockMap = new HashMap<>();
        
        try {
            CatalogueStockDTO[] stockData = webClientBuilder.build().get()
                    .uri("http://service-catalogue/api/catalogue", uriBuilder -> uriBuilder
                            .queryParam("skuCode", skuCodes)
                            .build())
                    .retrieve()
                    .bodyToMono(CatalogueStockDTO[].class)
                    .block();
            
            if (stockData != null) {
                Arrays.stream(stockData).forEach(s -> stockMap.put(s.getSkuCode(), s.getQuantité()));
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération du stock: " + e.getMessage());
            // Fallback: stock 0 (implied by default map behavior below)
        }

        return produits.stream()
                .map(p -> mapToProduitResponse(p, stockMap.getOrDefault(p.getId(), 0)))
                .toList();
    }

    private ProduitResponse mapToProduitResponse(Produit produit, Integer quantity) {
        return ProduitResponse.builder()
                .id(produit.getId())
                .libelle(produit.getLibelle())
                .prix(produit.getPrix())
                .description(produit.getDescription())
                .image(produit.getImage())
                .quantite(quantity)
                .build();
    }
    
    // Minimal DTO to parse response from Catalogue
    @lombok.Data
    @lombok.NoArgsConstructor
    @lombok.AllArgsConstructor
    static class CatalogueStockDTO {
        private String skuCode;
        private Integer quantité;
        private Boolean estEnStock;
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduit(@RequestBody ProduitRequest produitRequest) {
        produitRepository.deleteById(produitRequest.getId());
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public void updateProduit(@RequestBody ProduitRequest produitRequest) {
        this.produitService.updateProduit(produitRequest);
    }
}
