package ENSAJ.service_gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallbackController {

    @GetMapping("/fallback/produit")
    public Mono<String> fallbackProduit() {
        return Mono.just("❌ Service Produit indisponible. Veuillez réessayer plus tard.");
    }

    @GetMapping("/fallback/commande")
    public Mono<String> fallbackCommande() {
        return Mono.just("❌ Service Commande indisponible. Veuillez réessayer plus tard.");
    }

    @GetMapping("/fallback/catalog")
    public Mono<String> fallbackCatalog() {
        return Mono.just("❌ Service Catalogue indisponible. Veuillez réessayer plus tard.");
    }
}