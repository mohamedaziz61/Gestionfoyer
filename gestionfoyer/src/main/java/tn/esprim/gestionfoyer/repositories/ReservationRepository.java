package tn.esprim.gestionfoyer.repositories;

import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprim.gestionfoyer.entities.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,String> {

    List<Reservation> findByAnneeUniversitaire(Date anneeUniversitaire);

    List<Reservation> findByChambre_Bloc_IdBlocAndAnneeUniversitaireGreaterThanEqualAndAnneeUniversitaireLessThanAndEstValideTrue(
            Long blocId, Date start, Date end);

    List<Reservation> findByEtudiants_CinAndAnneeUniversitaireGreaterThanEqualAndAnneeUniversitaireLessThanAndEstValideTrue(
            long cin, Date start, Date end);

    @Query("""
            select r from Reservation r
            where r.anneeUniversitaire >= :start
              and r.anneeUniversitaire < :end
              and r.chambre.bloc.foyer.universite.nomUniversite = :nomUniversite
            """)
    List<Reservation> findByAnneeUniversitaireAndNomUniversite(
            @Param("start") Date start,
            @Param("end") Date end,
            @Param("nomUniversite") String nomUniversite);
}
