package tn.esprit.tpfoyer.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entity.Chambre;
import tn.esprit.tpfoyer.mapper.ChambreMapperMS;
import tn.esprit.tpfoyer.service.IChambreService;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des Chambres avec DTOs
 */
@RestController
@AllArgsConstructor
@RequestMapping("/chambre")
public class ChambreController {

    private final IChambreService chambreService;
    private final ChambreMapperMS chambreMapperMS;

    @GetMapping
    public List<ChambreDTO> getChambres() {
        List<Chambre> chambres = chambreService.findAllChambres();
        return chambreMapperMS.toDTOList(chambres);
    }

    @GetMapping("/{chambre-id}")
    public ChambreDTO findChambreByID(@PathVariable("chambre-id") Long idChambre) {
        Chambre chambre = chambreService.findChambre(idChambre);
        return chambreMapperMS.toDTO(chambre);
    }

    @PostMapping
    public ChambreDTO addChambre(@RequestBody ChambreDTO chambreDTO) {
        Chambre chambre = chambreMapperMS.toEntity(chambreDTO);
        Chambre savedChambre = chambreService.addOrUpdateChambre(chambre);
        return chambreMapperMS.toDTO(savedChambre);
    }

    @PutMapping
    public ChambreDTO updateChambre(@RequestBody ChambreDTO chambreDTO) {
        Chambre chambre = chambreMapperMS.toEntity(chambreDTO);
        Chambre updatedChambre = chambreService.addOrUpdateChambre(chambre);
        return chambreMapperMS.toDTO(updatedChambre);
    }

    @DeleteMapping("/{chambre-id}")
    public void removeChambre(@PathVariable("chambre-id") Long idChambre) {
        chambreService.removeChambre(idChambre);
    }

    @PutMapping("/{chambre-id}/etudiant/{etudiant-id}")
    public void affecterEtudiantAChambre(@PathVariable("chambre-id") Long idChambre, @PathVariable("etudiant-id") Long idEtudiant) {
        chambreService.affecterEtudiantAChambre(idEtudiant, idChambre);
    }

    /**
     * Désaffecte un étudiant d'une chambre
     * Exemple: DELETE /chambre/{chambre-id}/etudiant/{etudiant-id}
     */
    @DeleteMapping("/{chambre-id}/etudiant/{etudiant-id}")
    public void desaffecterEtudiantDeChambre(@PathVariable("chambre-id") Long idChambre, @PathVariable("etudiant-id") Long idEtudiant) {
        chambreService.desaffecterEtudiantDeChambre(idEtudiant, idChambre);
    }
}
