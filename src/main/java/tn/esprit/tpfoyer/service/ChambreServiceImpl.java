package tn.esprit.tpfoyer.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.entity.Chambre;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.entity.Reservation;
import tn.esprit.tpfoyer.entity.TypeChambre;
import tn.esprit.tpfoyer.repository.BlocRepository;
import tn.esprit.tpfoyer.repository.ChambreRepository;
import tn.esprit.tpfoyer.repository.EtudiantRepository;
import tn.esprit.tpfoyer.repository.ReservationRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class ChambreServiceImpl implements IChambreService {

    final ChambreRepository chambreRepository;
    final BlocRepository blocRepository;
    final EtudiantRepository etudiantRepository;
    final ReservationRepository reservationRepository;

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

    @Override
    public void affecterReservationAChambre(String idReservation, Long idChambre) {
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        Reservation reservation = reservationRepository.findById(idReservation).orElse(null);
        if (chambre != null && reservation != null) {
            Set<Reservation> res = chambre.getReservations();
            if (res == null) {
                res = new HashSet<>();
            }
            // Avoid duplicates
            if (!res.contains(reservation)) {
                res.add(reservation);
                chambre.setReservations(res);
                chambreRepository.save(chambre);
            }
        }
    }

    @Override
    public void desaffecterReservationDeChambre(String idReservation, Long idChambre) {
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        Reservation reservation = reservationRepository.findById(idReservation).orElse(null);
        if (chambre != null && reservation != null) {
            Set<Reservation> res = chambre.getReservations();
            if (res != null && res.contains(reservation)) {
                res.remove(reservation);
                chambre.setReservations(res);
                chambreRepository.save(chambre);
            }
        }
    }

    @Override
    public List<Chambre> findChambresByType(TypeChambre typeC) {
        return chambreRepository.findByTypeC(typeC);
    }

    @Override
    public Chambre findChambreByNumero(Long numeroChambre) {
        return chambreRepository.findByNumeroChambre(numeroChambre);
    }
}
