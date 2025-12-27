package ENSAJ.service_gateway.routes;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Routes {

        @Bean
        public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
                return builder.routes()
                                // --- Authentification Keycloak (doit être avant les autres routes) ---
                                // Réécrit /api/auth/token vers /realms/spring-boot-microservices-realm/protocol/openid-connect/token
                                .route("keycloak-auth", r -> r
                                                .path("/api/auth/token")
                                                .filters(f -> f.rewritePath("/api/auth/token", "/realms/spring-boot-microservices-realm/protocol/openid-connect/token"))
                                                .uri("http://localhost:9191"))

                                // --- Service Produit ---
                                .route("service-produit", r -> r
                                                .path("/api/produit/**")
                                                .filters(f -> f.circuitBreaker(config -> config
                                                                .setName("serviceProduitCircuitBreaker")
                                                                .setFallbackUri("forward:/fallback/produit")))
                                                .uri("lb://service-produit"))

                                // --- Service Commande ---
                                .route("service-commande", r -> r
                                                .path("/api/commande/**")
                                                .filters(f -> f.circuitBreaker(config -> config
                                                                .setName("serviceCommandeCircuitBreaker")
                                                                .setFallbackUri("forward:/fallback/commande"))) // Pointe
                                                                                                                // vers
                                                                                                                // la
                                                                                                                // nouvelle
                                                                                                                // méthode
                                                .uri("lb://service-commande"))

                                // --- Service Catalogue ---
                                .route("service-catalogue", r -> r
                                                .path("/api/catalogue/**")
                                                .filters(f -> f.circuitBreaker(config -> config
                                                                .setName("serviceCatalogCircuitBreaker")
                                                                .setFallbackUri("forward:/fallback/catalog")))
                                                .uri("lb://service-catalogue"))
                                .build();
        }
}