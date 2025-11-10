package tn.esprit.tpfoyer.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.ReservationDTO;
import tn.esprit.tpfoyer.entity.Reservation;
import tn.esprit.tpfoyer.mapper.ReservationMapperMS;
import tn.esprit.tpfoyer.service.IReservationService;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des Réservations avec DTOs
 */
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {

    private final IReservationService reservationService;
    private final ReservationMapperMS reservationMapperMS;

    @GetMapping
    public List<ReservationDTO> getReservations() {
        List<Reservation> reservations = reservationService.findAllReservations();
        return reservationMapperMS.toDTOList(reservations);
    }

    @GetMapping("/{reservation-id}")
    public ReservationDTO findReservationById(@PathVariable("reservation-id") String idReservation) {
        Reservation reservation = reservationService.findReservation(idReservation);
        return reservationMapperMS.toDTO(reservation);
    }

    @PostMapping
    public ReservationDTO addReservation(@RequestBody ReservationDTO reservationDTO) {
        Reservation reservation = reservationMapperMS.toEntity(reservationDTO);
        Reservation savedReservation = reservationService.addOrUpdateReservation(reservation);
        return reservationMapperMS.toDTO(savedReservation);
    }

    @PutMapping
    public ReservationDTO updateReservation(@RequestBody ReservationDTO reservationDTO) {
        Reservation reservation = reservationMapperMS.toEntity(reservationDTO);
        Reservation updatedReservation = reservationService.addOrUpdateReservation(reservation);
        return reservationMapperMS.toDTO(updatedReservation);
    }

    @DeleteMapping("/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") String idReservation) {
        reservationService.removeReservation(idReservation);
    }
}
