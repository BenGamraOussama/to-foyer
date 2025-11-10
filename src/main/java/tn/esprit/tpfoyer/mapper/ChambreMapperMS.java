package tn.esprit.tpfoyer.mapper;

import org.mapstruct.*;
import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entity.Chambre;

import java.util.List;

/**
 * Mapper MapStruct pour la conversion entre Chambre et ChambreDTO
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ChambreMapperMS {

    @Mapping(source = "bloc.idBloc", target = "blocId")
    @Mapping(source = "bloc.nomBloc", target = "blocNom")
    @Mapping(target = "nombreReservations", expression = "java(chambre.getReservations() != null ? chambre.getReservations().size() : null)")
    ChambreDTO toDTO(Chambre chambre);

    @Mapping(target = "bloc", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Chambre toEntity(ChambreDTO dto);

    List<ChambreDTO> toDTOList(List<Chambre> chambres);

    List<Chambre> toEntityList(List<ChambreDTO> dtos);

    @Mapping(target = "idChambre", ignore = true)
    @Mapping(target = "bloc", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(ChambreDTO dto, @MappingTarget Chambre chambre);
}
