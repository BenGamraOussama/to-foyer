package tn.esprit.tpfoyer.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.entity.Foyer;
import tn.esprit.tpfoyer.repository.BlocRepository;
import tn.esprit.tpfoyer.repository.FoyerRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class FoyerServiceImpl implements IFoyerService {

    final FoyerRepository foyerRepository;
    final BlocRepository blocRepository;

    @Override
    public List<Foyer> findAllFoyers() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer findFoyer(Long idFoyer) {
        return foyerRepository.findById(idFoyer).orElse(null);
    }

    @Override
    public Foyer addOrUpdateFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public void removeFoyer(Long idFoyer) {
        foyerRepository.deleteById(idFoyer);
    }

    @Override
    public void affecterBlocAFoyer(Long idBloc, Long idFoyer) {
        Foyer foyer = foyerRepository.findById(idFoyer).orElse(null);
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        if (foyer != null && bloc != null) {
            bloc.setFoyer(foyer);
            blocRepository.save(bloc);
        }
    }
}
