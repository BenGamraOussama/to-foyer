package tn.esprit.tpfoyer.mapper;

import tn.esprit.tpfoyer.dto.FoyerDTO;
import tn.esprit.tpfoyer.entity.Foyer;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe de mapping manuel entre l'entité Foyer et le DTO FoyerDTO
 */
public class FoyerMapper {

    public static FoyerDTO toDTO(Foyer foyer) {
        if (foyer == null) {
            return null;
        }

        FoyerDTO dto = new FoyerDTO();
        dto.setIdFoyer(foyer.getIdFoyer());
        dto.setNomFoyer(foyer.getNomFoyer());
        dto.setCapaciteFoyer(foyer.getCapaciteFoyer());

        if (foyer.getUniversite() != null) {
            dto.setUniversiteId(foyer.getUniversite().getIdUniversite());
            dto.setUniversiteNom(foyer.getUniversite().getNomUniversite());
        }

        if (foyer.getBlocs() != null) {
            dto.setNombreBlocs(foyer.getBlocs().size());
        }

        return dto;
    }

    public static Foyer toEntity(FoyerDTO dto) {
        if (dto == null) {
            return null;
        }

        Foyer foyer = new Foyer();
        foyer.setIdFoyer(dto.getIdFoyer());
        foyer.setNomFoyer(dto.getNomFoyer());
        foyer.setCapaciteFoyer(dto.getCapaciteFoyer());

        return foyer;
    }

    public static List<FoyerDTO> toDTOList(List<Foyer> foyers) {
        if (foyers == null) {
            return null;
        }
        return foyers.stream()
                .map(FoyerMapper::toDTO)
                .collect(Collectors.toList());
    }

    public static List<Foyer> toEntityList(List<FoyerDTO> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream()
                .map(FoyerMapper::toEntity)
                .collect(Collectors.toList());
    }

    public static void updateEntityFromDTO(FoyerDTO dto, Foyer foyer) {
        if (dto == null || foyer == null) {
            return;
        }

        foyer.setNomFoyer(dto.getNomFoyer());
        foyer.setCapaciteFoyer(dto.getCapaciteFoyer());
    }
}
