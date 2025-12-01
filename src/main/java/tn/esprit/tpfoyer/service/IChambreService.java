package tn.esprit.tpfoyer.service;

import tn.esprit.tpfoyer.entity.Chambre;
import tn.esprit.tpfoyer.entity.TypeChambre;
import java.util.List;

public interface IChambreService {
    List<Chambre> findAllChambres();
    Chambre findChambre(Long idChambre);
    Chambre addOrUpdateChambre(Chambre chambre);
    void removeChambre(Long idChambre);
    void affecterEtudiantAChambre(Long idEtudiant, Long idChambre);
    void desaffecterEtudiantDeChambre(Long idEtudiant, Long idChambre);
    void affecterReservationAChambre(String idReservation, Long idChambre);
    void desaffecterReservationDeChambre(String idReservation, Long idChambre);
    List<Chambre> findChambresByType(TypeChambre typeC);
    Chambre findChambreByNumero(Long numeroChambre);
}
