package tn.esprit.tpfoyer.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.entity.Chambre;
import tn.esprit.tpfoyer.repository.EtudiantRepository;
import tn.esprit.tpfoyer.repository.ChambreRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class EtudiantServiceImpl implements IEtudiantService {

    final EtudiantRepository etudiantRepository;
    final ChambreRepository chambreRepository;

    @Override
    public List<Etudiant> findAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant findEtudiant(Long idEtudiant) {
        return etudiantRepository.findById(idEtudiant).orElse(null);
    }

    @Override
    public Etudiant addOrUpdateEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void removeEtudiant(Long idEtudiant) {
        etudiantRepository.deleteById(idEtudiant);
    }

    @Override
    public void desaffecterChambreDeEtudiant(Long idEtudiant, Long idChambre) {
        Etudiant etudiant = etudiantRepository.findById(idEtudiant).orElse(null);
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        if (etudiant != null && chambre != null && chambre.equals(etudiant.getChambre())) {
            etudiant.setChambre(null);
            etudiantRepository.save(etudiant);
        }
    }

    @Override
    public List<Etudiant> findEtudiantsByCin(Long cin) {
        return etudiantRepository.findEtudiantsByCin(cin);
    }
}
