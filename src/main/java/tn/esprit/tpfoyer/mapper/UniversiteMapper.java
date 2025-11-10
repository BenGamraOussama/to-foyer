package tn.esprit.tpfoyer.mapper;

import tn.esprit.tpfoyer.dto.UniversiteDTO;
import tn.esprit.tpfoyer.entity.Universite;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe de mapping manuel entre l'entité Université et le DTO UniversiteDTO
 */
public class UniversiteMapper {

    public static UniversiteDTO toDTO(Universite universite) {
        if (universite == null) {
            return null;
        }

        UniversiteDTO dto = new UniversiteDTO();
        dto.setIdUniversite(universite.getIdUniversite());
        dto.setNomUniversite(universite.getNomUniversite());
        dto.setAdresse(universite.getAdresse());

        if (universite.getFoyer() != null) {
            dto.setFoyerId(universite.getFoyer().getIdFoyer());
            dto.setFoyerNom(universite.getFoyer().getNomFoyer());
        }

        return dto;
    }

    public static Universite toEntity(UniversiteDTO dto) {
        if (dto == null) {
            return null;
        }

        Universite universite = new Universite();
        universite.setIdUniversite(dto.getIdUniversite());
        universite.setNomUniversite(dto.getNomUniversite());
        universite.setAdresse(dto.getAdresse());

        return universite;
    }

    public static List<UniversiteDTO> toDTOList(List<Universite> universites) {
        if (universites == null) {
            return null;
        }
        return universites.stream()
                .map(UniversiteMapper::toDTO)
                .collect(Collectors.toList());
    }

    public static List<Universite> toEntityList(List<UniversiteDTO> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream()
                .map(UniversiteMapper::toEntity)
                .collect(Collectors.toList());
    }

    public static void updateEntityFromDTO(UniversiteDTO dto, Universite universite) {
        if (dto == null || universite == null) {
            return;
        }

        universite.setNomUniversite(dto.getNomUniversite());
        universite.setAdresse(dto.getAdresse());
    }
}
