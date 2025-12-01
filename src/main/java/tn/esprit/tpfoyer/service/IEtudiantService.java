package tn.esprit.tpfoyer.service;

import tn.esprit.tpfoyer.entity.Etudiant;
import java.util.List;

public interface IEtudiantService {
    List<Etudiant> findAllEtudiants();
    Etudiant findEtudiant(Long idEtudiant);
    Etudiant addOrUpdateEtudiant(Etudiant etudiant);
    void removeEtudiant(Long idEtudiant);
    void desaffecterChambreDeEtudiant(Long idEtudiant, Long idChambre);

    List<Etudiant> findEtudiantsByCin(Long cin);
}
