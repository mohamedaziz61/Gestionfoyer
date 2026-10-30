package tn.esprim.gestionfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprim.gestionfoyer.entities.Reservation;



public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    
}
