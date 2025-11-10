package tn.esprit.tpfoyer.mapper;

import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entity.Chambre;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe de mapping manuel entre l'entité Chambre et le DTO ChambreDTO
 */
public class ChambreMapper {

    public static ChambreDTO toDTO(Chambre chambre) {
        if (chambre == null) {
            return null;
        }

        ChambreDTO dto = new ChambreDTO();
        dto.setIdChambre(chambre.getIdChambre());
        dto.setNumeroChambre(chambre.getNumeroChambre());
        dto.setTypeC(chambre.getTypeC());

        if (chambre.getBloc() != null) {
            dto.setBlocId(chambre.getBloc().getIdBloc());
            dto.setBlocNom(chambre.getBloc().getNomBloc());
        }

        if (chambre.getReservations() != null) {
            dto.setNombreReservations(chambre.getReservations().size());
        }

        return dto;
    }

    public static Chambre toEntity(ChambreDTO dto) {
        if (dto == null) {
            return null;
        }

        Chambre chambre = new Chambre();
        chambre.setIdChambre(dto.getIdChambre());
        chambre.setNumeroChambre(dto.getNumeroChambre());
        chambre.setTypeC(dto.getTypeC());

        return chambre;
    }

    public static List<ChambreDTO> toDTOList(List<Chambre> chambres) {
        if (chambres == null) {
            return null;
        }
        return chambres.stream()
                .map(ChambreMapper::toDTO)
                .collect(Collectors.toList());
    }

    public static List<Chambre> toEntityList(List<ChambreDTO> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream()
                .map(ChambreMapper::toEntity)
                .collect(Collectors.toList());
    }

    public static void updateEntityFromDTO(ChambreDTO dto, Chambre chambre) {
        if (dto == null || chambre == null) {
            return;
        }

        chambre.setNumeroChambre(dto.getNumeroChambre());
        chambre.setTypeC(dto.getTypeC());
    }
}
