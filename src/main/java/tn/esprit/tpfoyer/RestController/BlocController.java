package tn.esprit.tpfoyer.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.BlocDTO;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.mapper.BlocMapper;
import tn.esprit.tpfoyer.mapper.BlocMapperMS;
import tn.esprit.tpfoyer.service.IBlocService;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des Blocs
 * Utilise des DTOs pour le transfert de données
 * Démontre l'utilisation du mapping manuel et MapStruct
 */
@RestController
@AllArgsConstructor
@RequestMapping("/bloc")
public class BlocController {

    private final IBlocService blocService;
    private final BlocMapperMS blocMapperMS; // Mapper MapStruct (injection automatique)

    /**
     * Récupère tous les blocs (avec MapStruct)
     * Exemple: GET /bloc
     */
    @GetMapping
    public List<BlocDTO> getBlocs() {
        List<Bloc> blocs = blocService.findAllBlocs();
        return blocMapperMS.toDTOList(blocs);
    }

    /**
     * Récupère un bloc par son ID (avec mapping manuel)
     * Exemple: GET /bloc/1
     */
    @GetMapping("/{bloc-id}")
    public BlocDTO findBlocById(@PathVariable("bloc-id") Long idBloc) {
        Bloc bloc = blocService.findBloc(idBloc);
        return BlocMapper.toDTO(bloc); // Utilisation du mapper manuel
    }

    @GetMapping("/unassigned")
    public List<BlocDTO> getUnassignedBlocs() {
        List<Bloc> blocs = blocService.findBlocsNotAssigned();
        return blocMapperMS.toDTOList(blocs);
    }

    @GetMapping("/capacity/greaterThan/{capacite}")
    public List<BlocDTO> getBlocsWithCapacityGreaterThan(@PathVariable("capacite") Long capacite) {
        List<Bloc> blocs = blocService.findBlocsWithCapacityGreaterThan(capacite);
        return blocMapperMS.toDTOList(blocs);
    }

    @GetMapping("/name/startsWith/{prefix}")
    public List<BlocDTO> getBlocsNameStartsWith(@PathVariable("prefix") String prefix) {
        List<Bloc> blocs = blocService.findBlocsNameStartsWith(prefix);
        return blocMapperMS.toDTOList(blocs);
    }

    @GetMapping("/name/{prefix}/capacity/greaterThan/{capacite}")
    public List<BlocDTO> getBlocsNameStartsWithAndCapacityGreaterThan(@PathVariable("prefix") String prefix, @PathVariable("capacite") Long capacite) {
        List<Bloc> blocs = blocService.findBlocsNameStartsWithAndCapacityGreaterThan(prefix, capacite);
        return blocMapperMS.toDTOList(blocs);
    }

    /**
     * Ajoute un nouveau bloc (avec MapStruct)
     * Exemple: POST /bloc
     * Body: {"nomBloc": "Bloc A", "capaciteBloc": 100}
     */
    @PostMapping
    public BlocDTO addBloc(@RequestBody BlocDTO blocDTO) {
        // Conversion DTO -> Entité
        Bloc bloc = blocMapperMS.toEntity(blocDTO);

        // Sauvegarde en base de données
        Bloc savedBloc = blocService.addOrUpdateBloc(bloc);

        // Conversion Entité -> DTO pour la réponse
        return blocMapperMS.toDTO(savedBloc);
    }

    /**
     * Met à jour un bloc existant (avec mapping manuel)
     * Exemple: PUT /bloc
     * Body: {"idBloc": 1, "nomBloc": "Bloc A Modifié", "capaciteBloc": 150}
     */
    @PutMapping
    public BlocDTO updateBloc(@RequestBody BlocDTO blocDTO) {
        // Conversion DTO -> Entité avec mapper manuel
        Bloc bloc = BlocMapper.toEntity(blocDTO);

        // Mise à jour en base de données
        Bloc updatedBloc = blocService.addOrUpdateBloc(bloc);

        // Conversion Entité -> DTO pour la réponse
        return BlocMapper.toDTO(updatedBloc);
    }

    /**
     * Supprime un bloc par son ID
     * Exemple: DELETE /bloc/1
     */
    @DeleteMapping("/{bloc-id}")
    public void removeBloc(@PathVariable("bloc-id") Long idBloc) {
        blocService.removeBloc(idBloc);
    }

    /**
     * Affecte une chambre à un bloc
     * Exemple: PUT /bloc/1/chambre/10
     */
    @PutMapping("/{bloc-id}/chambre/{chambre-id}")
    public void affecterChambreABloc(@PathVariable("bloc-id") Long idBloc, @PathVariable("chambre-id") Long idChambre) {
        blocService.affecterChambreABloc(idChambre, idBloc);
    }

    /**
     * Désaffecte une chambre d'un bloc
     * Exemple: DELETE /bloc/{bloc-id}/chambre/{chambre-id}
     */
    @DeleteMapping("/{bloc-id}/chambre/{chambre-id}")
    public void desaffecterChambreDeBloc(@PathVariable("bloc-id") Long idBloc, @PathVariable("chambre-id") Long idChambre) {
        blocService.desaffecterChambreDeBloc(idChambre, idBloc);
    }
}
