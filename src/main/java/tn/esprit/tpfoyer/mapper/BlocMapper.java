package tn.esprit.tpfoyer.mapper;

import tn.esprit.tpfoyer.dto.BlocDTO;
import tn.esprit.tpfoyer.entity.Bloc;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe de mapping manuel entre l'entité Bloc et le DTO BlocDTO
 */
public class BlocMapper {

    /**
     * Convertit une entité Bloc en BlocDTO
     * @param bloc l'entité à convertir
     * @return le DTO correspondant
     */
    public static BlocDTO toDTO(Bloc bloc) {
        if (bloc == null) {
            return null;
        }

        BlocDTO dto = new BlocDTO();
        dto.setIdBloc(bloc.getIdBloc());
        dto.setNomBloc(bloc.getNomBloc());
        dto.setCapaciteBloc(bloc.getCapaciteBloc());

        // Mapping des relations
        if (bloc.getFoyer() != null) {
            dto.setFoyerId(bloc.getFoyer().getIdFoyer());
            dto.setFoyerNom(bloc.getFoyer().getNomFoyer());
        }

        // Nombre de chambres
        if (bloc.getChambres() != null) {
            dto.setNombreChambres(bloc.getChambres().size());
        }

        return dto;
    }

    /**
     * Convertit un BlocDTO en entité Bloc
     * @param dto le DTO à convertir
     * @return l'entité correspondante
     */
    public static Bloc toEntity(BlocDTO dto) {
        if (dto == null) {
            return null;
        }

        Bloc bloc = new Bloc();
        bloc.setIdBloc(dto.getIdBloc());
        bloc.setNomBloc(dto.getNomBloc());
        bloc.setCapaciteBloc(dto.getCapaciteBloc());

        // Note: Les relations complexes (Foyer, Chambres) doivent être gérées
        // dans le service en récupérant les entités depuis la base de données
        // On ne peut pas les recréer à partir du DTO seul

        return bloc;
    }

    /**
     * Convertit une liste d'entités Bloc en liste de BlocDTO
     * @param blocs la liste d'entités à convertir
     * @return la liste de DTOs correspondante
     */
    public static List<BlocDTO> toDTOList(List<Bloc> blocs) {
        if (blocs == null) {
            return null;
        }
        return blocs.stream()
                .map(BlocMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Convertit une liste de BlocDTO en liste d'entités Bloc
     * @param dtos la liste de DTOs à convertir
     * @return la liste d'entités correspondante
     */
    public static List<Bloc> toEntityList(List<BlocDTO> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream()
                .map(BlocMapper::toEntity)
                .collect(Collectors.toList());
    }

    /**
     * Met à jour une entité Bloc existante avec les données d'un DTO
     * @param dto le DTO source
     * @param bloc l'entité à mettre à jour
     */
    public static void updateEntityFromDTO(BlocDTO dto, Bloc bloc) {
        if (dto == null || bloc == null) {
            return;
        }

        bloc.setNomBloc(dto.getNomBloc());
        bloc.setCapaciteBloc(dto.getCapaciteBloc());
        // Les relations doivent être gérées dans le service
    }
}
