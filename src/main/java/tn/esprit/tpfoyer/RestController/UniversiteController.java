package tn.esprit.tpfoyer.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.UniversiteDTO;
import tn.esprit.tpfoyer.entity.Universite;
import tn.esprit.tpfoyer.mapper.UniversiteMapperMS;
import tn.esprit.tpfoyer.service.IUniversiteService;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des Universités avec DTOs
 */
@RestController
@AllArgsConstructor
@RequestMapping("/universite")
public class UniversiteController {

    private final IUniversiteService universiteService;
    private final UniversiteMapperMS universiteMapperMS;

    @GetMapping
    public List<UniversiteDTO> getUniversites() {
        List<Universite> universites = universiteService.findAllUniversites();
        return universiteMapperMS.toDTOList(universites);
    }

    @GetMapping("/{universite-id}")
    public UniversiteDTO findUniversiteById(@PathVariable("universite-id") Long idUniversite) {
        Universite universite = universiteService.findUniversite(idUniversite);
        return universiteMapperMS.toDTO(universite);
    }

    @PostMapping
    public UniversiteDTO addUniversite(@RequestBody UniversiteDTO universiteDTO) {
        Universite universite = universiteMapperMS.toEntity(universiteDTO);
        Universite savedUniversite = universiteService.addOrUpdateUniversite(universite);
        return universiteMapperMS.toDTO(savedUniversite);
    }

    @PutMapping
    public UniversiteDTO updateUniversite(@RequestBody UniversiteDTO universiteDTO) {
        Universite universite = universiteMapperMS.toEntity(universiteDTO);
        Universite updatedUniversite = universiteService.addOrUpdateUniversite(universite);
        return universiteMapperMS.toDTO(updatedUniversite);
    }

    @DeleteMapping("/{universite-id}")
    public void removeUniversite(@PathVariable("universite-id") Long idUniversite) {
        universiteService.removeUniversite(idUniversite);
    }

    @PutMapping("/{universite-id}/foyer/{foyer-id}")
    public void affecterFoyerAUniversite(@PathVariable("universite-id") Long idUniversite, @PathVariable("foyer-id") Long idFoyer) {
        universiteService.affecterFoyerAUniversite(idFoyer, idUniversite);
    }
}
