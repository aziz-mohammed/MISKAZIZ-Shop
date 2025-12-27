package ENSAJ.service_produit.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
// une classe DTO pour les reponses du client
public class ProduitResponse {
    @Id
    private String id;
    private String libelle;
    private String description;
    private Double prix;
    private String image;
    private Integer quantite;
}
