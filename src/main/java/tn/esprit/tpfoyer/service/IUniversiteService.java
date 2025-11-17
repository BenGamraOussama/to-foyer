package tn.esprit.tpfoyer.service;

import tn.esprit.tpfoyer.entity.Universite;
import java.util.List;

public interface IUniversiteService {
    List<Universite> findAllUniversites();
    Universite findUniversite(Long idUniversite);
    Universite addOrUpdateUniversite(Universite universite);
    void removeUniversite(Long idUniversite);
    void affecterFoyerAUniversite(Long idFoyer, Long idUniversite);
}
