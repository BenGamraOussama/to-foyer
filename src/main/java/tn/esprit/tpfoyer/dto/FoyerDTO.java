package tn.esprit.tpfoyer.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * DTO pour l'entité Foyer
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FoyerDTO {

    Long idFoyer;
    
    String nomFoyer;
    
    Long capaciteFoyer;
    
    // Relation OneToOne avec Université
    Long universiteId;
    
    String universiteNom;
    
    // Nombre de blocs associés
    Integer nombreBlocs;
}
