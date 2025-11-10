package tn.esprit.tpfoyer.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * DTO pour l'entité Université
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UniversiteDTO {

    Long idUniversite;
    
    String nomUniversite;
    
    String adresse;
    
    // Relation OneToOne avec Foyer
    Long foyerId;
    
    String foyerNom;
}
