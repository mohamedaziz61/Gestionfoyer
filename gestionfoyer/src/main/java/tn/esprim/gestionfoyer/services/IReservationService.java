package tn.esprim.gestionfoyer.services;

import tn.esprim.gestionfoyer.entities.Reservation;

import java.util.List;

public interface IReservationService extends IService<Reservation, Long> {
    List<Reservation> retrieveAllReservations();
    Reservation retrieveReservation(Long reservationId);
    Reservation addReservation(Reservation r);
    void removeReservation(Long reservationId);
    Reservation modifyReservation(Reservation reservation);
    List<Reservation> findByAnneeUniversitaire(String anneeUniversitaire);
}
