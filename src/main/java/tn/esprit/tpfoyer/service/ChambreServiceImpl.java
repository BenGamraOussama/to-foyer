package tn.esprit.tpfoyer.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.entity.Chambre;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.repository.BlocRepository;
import tn.esprit.tpfoyer.repository.ChambreRepository;
import tn.esprit.tpfoyer.repository.EtudiantRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ChambreServiceImpl implements IChambreService {

    final ChambreRepository chambreRepository;
    final BlocRepository blocRepository;
    final EtudiantRepository etudiantRepository;

    @Override
    public List<Chambre> findAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre findChambre(Long idChambre) {
        return chambreRepository.findById(idChambre).orElse(null);
    }

    @Override
    public Chambre addOrUpdateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void removeChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);
    }

    @Override
    public void affecterEtudiantAChambre(Long idEtudiant, Long idChambre) {
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        Etudiant etudiant = etudiantRepository.findById(idEtudiant).orElse(null);
        if (chambre != null && etudiant != null) {
            etudiant.setChambre(chambre);
            etudiantRepository.save(etudiant);
        }
    }

    @Override
    public void desaffecterEtudiantDeChambre(Long idEtudiant, Long idChambre) {
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        Etudiant etudiant = etudiantRepository.findById(idEtudiant).orElse(null);
        if (chambre != null && etudiant != null && chambre.equals(etudiant.getChambre())) {
            // Remove association
            etudiant.setChambre(null);
            etudiantRepository.save(etudiant);
        }
    }
}
