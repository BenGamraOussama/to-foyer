package tn.esprit.tpfoyer.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entity.Reservation;
import tn.esprit.tpfoyer.service.IReservationService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {

    private final IReservationService reservationService;

    @GetMapping
    public List<Reservation> getReservations() {
        return reservationService.findAllReservations();
    }

    @GetMapping("/{reservation-id}")
    public Reservation findReservationById(@PathVariable("reservation-id") String idReservation) {
        return reservationService.findReservation(idReservation);
    }

    @PostMapping
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addOrUpdateReservation(reservation);
    }

    @PutMapping
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.addOrUpdateReservation(reservation);
    }

    @DeleteMapping("/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") String idReservation) {
        reservationService.removeReservation(idReservation);
    }
}
