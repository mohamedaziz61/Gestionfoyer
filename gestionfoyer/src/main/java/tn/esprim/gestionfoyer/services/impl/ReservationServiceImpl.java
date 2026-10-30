package tn.esprim.gestionfoyer.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.Reservation;
import tn.esprim.gestionfoyer.repositories.ReservationRepository;
import tn.esprim.gestionfoyer.services.IReservationService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ReservationServiceImpl implements IReservationService {
    private final ReservationRepository reservationRepository;

    public ReservationServiceImpl(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }

    @Override
    public Optional<Reservation> getById(Long id) {
        return reservationRepository.findById(id);
    }

    @Override
    public Reservation add(Reservation entity) {
        return reservationRepository.save(entity);
    }

    @Override
    public Reservation update(Reservation entity) {
        return reservationRepository.save(entity);
    }

    @Override
    public void delete(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public List<Reservation> findByAnneeUniversitaire(String anneeUniversitaire) {
        return reservationRepository.findByAnneeUniversitaire(anneeUniversitaire);
    }

    @Override
    public List<Reservation> retrieveAllReservations() {
        return getAll();
    }

    @Override
    public Reservation retrieveReservation(Long reservationId) {
        return getById(reservationId).orElse(null);
    }

    @Override
    public Reservation addReservation(Reservation r) {
        return add(r);
    }

    @Override
    public void removeReservation(Long reservationId) {
        delete(reservationId);
    }

    @Override
    public Reservation modifyReservation(Reservation reservation) {
        return update(reservation);
    }
}
