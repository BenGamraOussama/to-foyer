package tn.esprit.tpfoyer.mapper;

import org.mapstruct.*;
import tn.esprit.tpfoyer.dto.ReservationDTO;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.entity.Reservation;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Mapper MapStruct pour la conversion entre Reservation et ReservationDTO
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ReservationMapperMS {

    @Mapping(target = "etudiantIds", expression = "java(mapEtudiantsToIds(reservation.getEtudiants()))")
    @Mapping(target = "nombreEtudiants", expression = "java(reservation.getEtudiants() != null ? reservation.getEtudiants().size() : null)")
    ReservationDTO toDTO(Reservation reservation);

    @Mapping(target = "etudiants", ignore = true)
    Reservation toEntity(ReservationDTO dto);

    List<ReservationDTO> toDTOList(List<Reservation> reservations);

    List<Reservation> toEntityList(List<ReservationDTO> dtos);

    @Mapping(target = "idReservation", ignore = true)
    @Mapping(target = "etudiants", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(ReservationDTO dto, @MappingTarget Reservation reservation);

    /**
     * Méthode helper pour mapper les étudiants vers leurs IDs
     */
    default Set<Long> mapEtudiantsToIds(Set<Etudiant> etudiants) {
        if (etudiants == null) {
            return null;
        }
        return etudiants.stream()
                .map(Etudiant::getIdEtudiant)
                .collect(Collectors.toSet());
    }
}
