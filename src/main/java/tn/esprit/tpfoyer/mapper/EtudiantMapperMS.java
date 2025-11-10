package tn.esprit.tpfoyer.mapper;

import org.mapstruct.*;
import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entity.Etudiant;

import java.util.List;

/**
 * Mapper MapStruct pour la conversion entre Etudiant et EtudiantDTO
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EtudiantMapperMS {

    @Mapping(target = "nombreReservations", expression = "java(etudiant.getReservations() != null ? etudiant.getReservations().size() : null)")
    EtudiantDTO toDTO(Etudiant etudiant);

    @Mapping(target = "reservations", ignore = true)
    Etudiant toEntity(EtudiantDTO dto);

    List<EtudiantDTO> toDTOList(List<Etudiant> etudiants);

    List<Etudiant> toEntityList(List<EtudiantDTO> dtos);

    @Mapping(target = "idEtudiant", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(EtudiantDTO dto, @MappingTarget Etudiant etudiant);
}
