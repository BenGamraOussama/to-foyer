package tn.esprit.tpfoyer.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.FoyerDTO;
import tn.esprit.tpfoyer.entity.Foyer;
import tn.esprit.tpfoyer.mapper.FoyerMapperMS;
import tn.esprit.tpfoyer.service.IFoyerService;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des Foyers avec DTOs
 */
@RestController
@AllArgsConstructor
@RequestMapping("/foyer")
public class FoyerController {

    private final IFoyerService foyerService;
    private final FoyerMapperMS foyerMapperMS;

    @GetMapping
    public List<FoyerDTO> getFoyers() {
        List<Foyer> foyers = foyerService.findAllFoyers();
        return foyerMapperMS.toDTOList(foyers);
    }

    @GetMapping("/{foyer-id}")
    public FoyerDTO findFoyerById(@PathVariable("foyer-id") Long idFoyer) {
        Foyer foyer = foyerService.findFoyer(idFoyer);
        return foyerMapperMS.toDTO(foyer);
    }

    @PostMapping
    public FoyerDTO addFoyer(@RequestBody FoyerDTO foyerDTO) {
        Foyer foyer = foyerMapperMS.toEntity(foyerDTO);
        Foyer savedFoyer = foyerService.addOrUpdateFoyer(foyer);
        return foyerMapperMS.toDTO(savedFoyer);
    }

    @PutMapping
    public FoyerDTO updateFoyer(@RequestBody FoyerDTO foyerDTO) {
        Foyer foyer = foyerMapperMS.toEntity(foyerDTO);
        Foyer updatedFoyer = foyerService.addOrUpdateFoyer(foyer);
        return foyerMapperMS.toDTO(updatedFoyer);
    }

    @DeleteMapping("/{foyer-id}")
    public void removeFoyer(@PathVariable("foyer-id") Long idFoyer) {
        foyerService.removeFoyer(idFoyer);
    }

    @PutMapping("/{foyer-id}/bloc/{bloc-id}")
    public void affecterBlocAFoyer(@PathVariable("foyer-id") Long idFoyer, @PathVariable("bloc-id") Long idBloc) {
        foyerService.affecterBlocAFoyer(idBloc, idFoyer);
    }
}
