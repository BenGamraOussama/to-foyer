package tn.esprit.tpfoyer.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.mapper.EtudiantMapperMS;
import tn.esprit.tpfoyer.service.IEtudiantService;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des Etudiants avec DTOs
 */
@RestController
@AllArgsConstructor
@RequestMapping("/etudiant")
public class EtudiantController {

    private final IEtudiantService etudiantService;
    private final EtudiantMapperMS etudiantMapperMS;

    @GetMapping
    public List<EtudiantDTO> getEtudiants() {
        List<Etudiant> etudiants = etudiantService.findAllEtudiants();
        return etudiantMapperMS.toDTOList(etudiants);
    }

    @GetMapping("/{etudiant-id}")
    public EtudiantDTO findEtudiantById(@PathVariable("etudiant-id") Long idEtudiant) {
        Etudiant etudiant = etudiantService.findEtudiant(idEtudiant);
        return etudiantMapperMS.toDTO(etudiant);
    }

    @PostMapping
    public EtudiantDTO addEtudiant(@RequestBody EtudiantDTO etudiantDTO) {
        Etudiant etudiant = etudiantMapperMS.toEntity(etudiantDTO);
        Etudiant savedEtudiant = etudiantService.addOrUpdateEtudiant(etudiant);
        return etudiantMapperMS.toDTO(savedEtudiant);
    }

    @PutMapping
    public EtudiantDTO updateEtudiant(@RequestBody EtudiantDTO etudiantDTO) {
        Etudiant etudiant = etudiantMapperMS.toEntity(etudiantDTO);
        Etudiant updatedEtudiant = etudiantService.addOrUpdateEtudiant(etudiant);
        return etudiantMapperMS.toDTO(updatedEtudiant);
    }

    @DeleteMapping("/{etudiant-id}")
    public void removeEtudiant(@PathVariable("etudiant-id") Long idEtudiant) {
        etudiantService.removeEtudiant(idEtudiant);
    }

    /**
     * Désaffecte la chambre d'un étudiant
     * Exemple: DELETE /etudiant/{etudiant-id}/chambre/{chambre-id}
     */
    @DeleteMapping("/{etudiant-id}/chambre/{chambre-id}")
    public void desaffecterChambreDeEtudiant(@PathVariable("etudiant-id") Long idEtudiant, @PathVariable("chambre-id") Long idChambre) {
        etudiantService.desaffecterChambreDeEtudiant(idEtudiant, idChambre);
    }

    @GetMapping("/cin/{cin}")
    public List<EtudiantDTO> findEtudiantsByCin(@PathVariable("cin") Long cin) {
        List<Etudiant> etudiants = etudiantService.findEtudiantsByCin(cin);
        return etudiantMapperMS.toDTOList(etudiants);
    }
}
