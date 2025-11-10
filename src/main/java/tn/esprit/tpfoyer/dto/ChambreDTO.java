package tn.esprit.tpfoyer.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.tpfoyer.entity.TypeChambre;

/**
 * DTO pour l'entité Chambre
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChambreDTO {

    Long idChambre;
    
    Long numeroChambre;
    
    TypeChambre typeC;
    
    // Relation ManyToOne avec Bloc
    Long blocId;
    
    String blocNom;
    
    // Nombre de réservations
    Integer nombreReservations;
}
