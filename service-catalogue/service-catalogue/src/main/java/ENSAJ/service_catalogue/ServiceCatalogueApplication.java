package ENSAJ.service_catalogue;

import ENSAJ.service_catalogue.model.Catalogue;
import ENSAJ.service_catalogue.repository.CatalogueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ServiceCatalogueApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceCatalogueApplication.class, args);
	}

}