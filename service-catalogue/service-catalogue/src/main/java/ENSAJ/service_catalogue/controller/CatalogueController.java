package ENSAJ.service_catalogue.controller;

import ENSAJ.service_catalogue.dto.CatalogueReponse;
import ENSAJ.service_catalogue.service.CatalogueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/catalogue")
public class CatalogueController {
    private final CatalogueService catalogueService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<CatalogueReponse> estEnStocke(@RequestParam List<String> skuCode) {
        return catalogueService.estEnStocke(skuCode);
    }

    @PutMapping("/{skuCode}/decrement/{quantite}")
    @ResponseStatus(HttpStatus.OK)
    public void decrementStock(@PathVariable String skuCode, @PathVariable int quantite) {
        catalogueService.decrementStock(skuCode, quantite);
    }
}