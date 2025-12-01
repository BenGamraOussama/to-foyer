package tn.esprit.tpfoyer.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.entity.Chambre;
import tn.esprit.tpfoyer.repository.BlocRepository;
import tn.esprit.tpfoyer.repository.ChambreRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class BlocServiceImpl implements IBlocService {

    final BlocRepository blocRepository;
    final ChambreRepository chambreRepository;

    @Override
    public List<Bloc> findAllBlocs() { return blocRepository.findAll(); }

    @Override
    public Bloc findBloc(Long idBloc) { return blocRepository.findById(idBloc).orElse(null); }

    @Override
    public Bloc addOrUpdateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public void removeBloc(Long idBloc) {
        blocRepository.deleteById(idBloc);
    }

    @Override
    public void affecterChambreABloc(Long idChambre, Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        if (bloc != null && chambre != null) {
            chambre.setBloc(bloc);
            chambreRepository.save(chambre);
        }
    }

    @Override
    public void desaffecterChambreDeBloc(Long idChambre, Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        if (bloc != null && chambre != null && bloc.equals(chambre.getBloc())) {
            chambre.setBloc(null);
            chambreRepository.save(chambre);
        }
    }

    public List<Bloc> findBlocsNotAssigned() {
        return blocRepository.findByFoyerIsNull();
    }

    public List<Bloc> findBlocsWithCapacityGreaterThan(Long capacite) {
        return blocRepository.findByCapaciteBlocGreaterThan(capacite);
    }

    public List<Bloc> findBlocsNameStartsWith(String prefix) {
        return blocRepository.findByNomBlocStartingWith(prefix);
    }

    public List<Bloc> findBlocsNameStartsWithAndCapacityGreaterThan(String prefix, Long capacite) {
        return blocRepository.findByNomBlocStartingWithAndCapaciteBlocGreaterThan(prefix, capacite);
    }
}
