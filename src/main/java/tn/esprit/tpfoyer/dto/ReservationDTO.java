package tn.esprit.tpfoyer.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;
import java.util.Date;
import java.util.Set;

/**
 * DTO pour l'entité Reservation
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ReservationDTO {

    String idReservation;
    
    Date anneeUniversitaire;
    
    boolean estValide;
    
    // Liste des IDs des étudiants
    Set<Long> etudiantIds;
    
    // Nombre d'étudiants
    Integer nombreEtudiants;
}
