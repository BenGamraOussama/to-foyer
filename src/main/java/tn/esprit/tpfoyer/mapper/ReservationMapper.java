package tn.esprit.tpfoyer.mapper;

import tn.esprit.tpfoyer.dto.ReservationDTO;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.entity.Reservation;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe de mapping manuel entre l'entité Reservation et le DTO ReservationDTO
 */
public class ReservationMapper {

    public static ReservationDTO toDTO(Reservation reservation) {
        if (reservation == null) {
            return null;
        }

        ReservationDTO dto = new ReservationDTO();
        dto.setIdReservation(reservation.getIdReservation());
        dto.setAnneeUniversitaire(reservation.getAnneeUniversitaire());
        dto.setEstValide(reservation.isEstValide());

        if (reservation.getEtudiants() != null) {
            dto.setEtudiantIds(
                reservation.getEtudiants().stream()
                    .map(Etudiant::getIdEtudiant)
                    .collect(Collectors.toSet())
            );
            dto.setNombreEtudiants(reservation.getEtudiants().size());
        }

        return dto;
    }

    public static Reservation toEntity(ReservationDTO dto) {
        if (dto == null) {
            return null;
        }

        Reservation reservation = new Reservation();
        reservation.setIdReservation(dto.getIdReservation());
        reservation.setAnneeUniversitaire(dto.getAnneeUniversitaire());
        reservation.setEstValide(dto.isEstValide());

        return reservation;
    }

    public static List<ReservationDTO> toDTOList(List<Reservation> reservations) {
        if (reservations == null) {
            return null;
        }
        return reservations.stream()
                .map(ReservationMapper::toDTO)
                .collect(Collectors.toList());
    }

    public static List<Reservation> toEntityList(List<ReservationDTO> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream()
                .map(ReservationMapper::toEntity)
                .collect(Collectors.toList());
    }

    public static void updateEntityFromDTO(ReservationDTO dto, Reservation reservation) {
        if (dto == null || reservation == null) {
            return;
        }

        reservation.setAnneeUniversitaire(dto.getAnneeUniversitaire());
        reservation.setEstValide(dto.isEstValide());
    }
}
