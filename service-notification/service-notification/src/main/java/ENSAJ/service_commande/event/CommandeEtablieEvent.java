package ENSAJ.service_commande.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommandeEtablieEvent {
    private String numCommande;
    private String nom;
    private String prenom;
    private String email;
}