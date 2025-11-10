package tn.esprit.tpfoyer.mapper;

import org.mapstruct.*;
import tn.esprit.tpfoyer.dto.UniversiteDTO;
import tn.esprit.tpfoyer.entity.Universite;

import java.util.List;

/**
 * Mapper MapStruct pour la conversion entre Université et UniversiteDTO
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UniversiteMapperMS {

    @Mapping(source = "foyer.idFoyer", target = "foyerId")
    @Mapping(source = "foyer.nomFoyer", target = "foyerNom")
    UniversiteDTO toDTO(Universite universite);

    @Mapping(target = "foyer", ignore = true)
    Universite toEntity(UniversiteDTO dto);

    List<UniversiteDTO> toDTOList(List<Universite> universites);

    List<Universite> toEntityList(List<UniversiteDTO> dtos);

    @Mapping(target = "idUniversite", ignore = true)
    @Mapping(target = "foyer", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(UniversiteDTO dto, @MappingTarget Universite universite);
}
