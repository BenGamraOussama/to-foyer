package tn.esprit.tpfoyer.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;
import java.util.Date;

/**
 * DTO pour l'entité Etudiant
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EtudiantDTO {

    Long idEtudiant;
    
    String nomEt;
    
    String prenomEt;
    
    Long cin;
    
    String ecole;
    
    Date dateNaissance;
    
    // Nombre de réservations
    Integer nombreReservations;
}
