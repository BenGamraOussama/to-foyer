package tn.esprit.tpfoyer.mapper;

import org.mapstruct.*;
import tn.esprit.tpfoyer.dto.BlocDTO;
import tn.esprit.tpfoyer.entity.Bloc;

import java.util.List;

/**
 * Mapper MapStruct pour la conversion entre Bloc et BlocDTO
 * MapStruct génère automatiquement l'implémentation au moment de la compilation
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BlocMapperMS {

    /**
     * Convertit une entité Bloc en BlocDTO
     * @param bloc l'entité à convertir
     * @return le DTO correspondant
     */
    @Mapping(source = "foyer.idFoyer", target = "foyerId")
    @Mapping(source = "foyer.nomFoyer", target = "foyerNom")
    @Mapping(target = "nombreChambres", expression = "java(bloc.getChambres() != null ? bloc.getChambres().size() : null)")
    BlocDTO toDTO(Bloc bloc);

    /**
     * Convertit un BlocDTO en entité Bloc
     * @param dto le DTO à convertir
     * @return l'entité correspondante
     */
    @Mapping(target = "foyer", ignore = true)
    @Mapping(target = "chambres", ignore = true)
    Bloc toEntity(BlocDTO dto);

    /**
     * Convertit une liste d'entités Bloc en liste de BlocDTO
     * @param blocs la liste d'entités à convertir
     * @return la liste de DTOs correspondante
     */
    List<BlocDTO> toDTOList(List<Bloc> blocs);

    /**
     * Convertit une liste de BlocDTO en liste d'entités Bloc
     * @param dtos la liste de DTOs à convertir
     * @return la liste d'entités correspondante
     */
    List<Bloc> toEntityList(List<BlocDTO> dtos);

    /**
     * Met à jour une entité Bloc existante avec les données d'un DTO
     * Ignore les champs null du DTO
     * @param dto le DTO source
     * @param bloc l'entité à mettre à jour
     */
    @Mapping(target = "idBloc", ignore = true)
    @Mapping(target = "foyer", ignore = true)
    @Mapping(target = "chambres", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(BlocDTO dto, @MappingTarget Bloc bloc);
}
