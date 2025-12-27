package ENSAJ.service_catalogue;

import ENSAJ.service_catalogue.model.Catalogue;
import ENSAJ.service_catalogue.repository.CatalogueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    @Bean
    public CommandLineRunner loadData(CatalogueRepository repository) {
        return args -> {
             // Initialise stock for 50 pets (PET001 to PET050)
             for (int i = 1; i <= 50; i++) {
                 String sku = String.format("PET%03d", i);
                 int quantity = 5 + (int)(Math.random() * 20); // Random stock between 5 and 25
                 createOrUpdate(repository, sku, quantity);
             }
             
             System.out.println("Données initialisées (Upsert) dans Service Catalogue - MISKAZIZ PetShop 🐾");
        };
    }

    private void createOrUpdate(CatalogueRepository repo, String sku, int qty) {
        Catalogue c = repo.findBySkuCode(sku).orElse(new Catalogue());
        c.setSkuCode(sku);
        c.setQuantité(qty);
        repo.save(c);
    }
}
