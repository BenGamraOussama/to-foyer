package tn.esprit.tpfoyer.mapper;

import org.mapstruct.*;
import tn.esprit.tpfoyer.dto.FoyerDTO;
import tn.esprit.tpfoyer.entity.Foyer;

import java.util.List;

/**
 * Mapper MapStruct pour la conversion entre Foyer et FoyerDTO
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FoyerMapperMS {

    @Mapping(source = "universite.idUniversite", target = "universiteId")
    @Mapping(source = "universite.nomUniversite", target = "universiteNom")
    @Mapping(target = "nombreBlocs", expression = "java(foyer.getBlocs() != null ? foyer.getBlocs().size() : null)")
    FoyerDTO toDTO(Foyer foyer);

    @Mapping(target = "universite", ignore = true)
    @Mapping(target = "blocs", ignore = true)
    Foyer toEntity(FoyerDTO dto);

    List<FoyerDTO> toDTOList(List<Foyer> foyers);

    List<Foyer> toEntityList(List<FoyerDTO> dtos);

    @Mapping(target = "idFoyer", ignore = true)
    @Mapping(target = "universite", ignore = true)
    @Mapping(target = "blocs", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(FoyerDTO dto, @MappingTarget Foyer foyer);
}
