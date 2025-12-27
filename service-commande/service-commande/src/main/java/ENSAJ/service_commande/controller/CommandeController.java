package ENSAJ.service_commande.controller;

import ENSAJ.service_commande.dto.CommandeRequest;
import ENSAJ.service_commande.service.CommandeService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/commande")
@RequiredArgsConstructor
public class CommandeController {

    private final CommandeService commandeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
   
    @CircuitBreaker(name = "catalogue", fallbackMethod = "fallbackMethod")
        public String établirCommande(@RequestBody CommandeRequest commandeRequest) {
        commandeService.établirCommande(commandeRequest);
        return "la commande établie avec succé";
    }

  
    public String fallbackMethod(CommandeRequest commandeRequest, RuntimeException runtimeException) {
        return "Problème de connexion, Veuillez réssayer ";
    }
}