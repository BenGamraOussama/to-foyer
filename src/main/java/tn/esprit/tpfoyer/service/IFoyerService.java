package tn.esprit.tpfoyer.service;

import tn.esprit.tpfoyer.entity.Foyer;
import java.util.List;

public interface IFoyerService {
    List<Foyer> findAllFoyers();
    Foyer findFoyer(Long idFoyer);
    Foyer addOrUpdateFoyer(Foyer foyer);
    void removeFoyer(Long idFoyer);
    void affecterBlocAFoyer(Long idBloc, Long idFoyer);
}
