package ENSAJ.service_catalogue.service;

import ENSAJ.service_catalogue.dto.CatalogueReponse;
import ENSAJ.service_catalogue.repository.CatalogueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CatalogueService {
    private final CatalogueRepository catalogueRepository;

    @Transactional(readOnly = true)
    public List<CatalogueReponse> estEnStocke(List<String> skuCodes) {
        return catalogueRepository.findBySkuCodeIn(skuCodes).stream()
                .map(catalogue ->
                        CatalogueReponse.builder()
                                .skuCode(catalogue.getSkuCode())
                                .quantité(catalogue.getQuantité())
                                .estEnStock(catalogue.getQuantité() > 0)
                                .build()
                ).toList();
    }
    @Transactional
    public void decrementStock(String skuCode, int quantite) {
        catalogueRepository.findBySkuCode(skuCode).ifPresent(catalogue -> {
            if (catalogue.getQuantité() >= quantite) {
                catalogue.setQuantité(catalogue.getQuantité() - quantite);
                catalogueRepository.save(catalogue);
            } else {
                throw new RuntimeException("Stock insuffisant pour le produit " + skuCode);
            }
        });
    }
}