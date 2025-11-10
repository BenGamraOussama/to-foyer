package tn.esprit.tpfoyer.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * DTO pour l'entité Bloc
 * Utilisé pour le transfert de données entre les couches de l'application
 * Sans les relations complexes pour éviter les problèmes de sérialisation
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BlocDTO {

    Long idBloc;
    
    String nomBloc;
    
    Long capaciteBloc;
    
    // Au lieu de l'objet Foyer complet, on utilise seulement son ID
    Long foyerId;
    
    String foyerNom;
    
    // Pour les chambres, on peut utiliser une collection d'IDs ou omettre
    // Dans cet exemple, on utilise le nombre de chambres
    Integer nombreChambres;
}
