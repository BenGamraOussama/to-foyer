package tn.esprit.tpfoyer.service;

import tn.esprit.tpfoyer.entity.Bloc;
import java.util.List;

public interface IBlocService {
    List<Bloc> findAllBlocs();
    Bloc findBloc(Long idBloc);
    Bloc addOrUpdateBloc(Bloc bloc);
    void removeBloc(Long idBloc);
    void affecterChambreABloc(Long idChambre, Long idBloc);
    void desaffecterChambreDeBloc(Long idChambre, Long idBloc);
    List<Bloc> findBlocsNotAssigned();
    List<Bloc> findBlocsWithCapacityGreaterThan(Long capacite);
    List<Bloc> findBlocsNameStartsWith(String prefix);
    List<Bloc> findBlocsNameStartsWithAndCapacityGreaterThan(String prefix, Long capacite);
}
