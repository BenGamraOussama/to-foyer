package tn.esprit.tpfoyer.service;

import tn.esprit.tpfoyer.entity.Reservation;
import java.util.List;

public interface IReservationService {
    List<Reservation> findAllReservations();
    Reservation findReservation(String idReservation);
    Reservation addOrUpdateReservation(Reservation reservation);
    void removeReservation(String idReservation);
}
