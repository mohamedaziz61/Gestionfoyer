package tn.esprim.gestionfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.TypeChambre;

import java.util.Date;
import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre,Long> {
    List<Chambre> findByBloc_IdBloc(Long blocId);

    @Query ("SELECT c " +
            "FROM Chambre c " +
            "WHERE c.numeroChambre IN :numeroChambres"
    )
    List<Chambre> findAllByNumeroChambreIn(List<Long> numeroChambres);

    List<Chambre> findByTypeC(TypeChambre typeC);

    @Query("""
            select c from Chambre c
            where c.bloc.foyer.universite.nomUniversite = :nomUniversite
              and c.typeC = :type
              and not exists (
                  select r.idReservation from Reservation r
                  where r.chambre = c
                    and r.estValide = true
                    and r.anneeUniversitaire >= :start
                    and r.anneeUniversitaire < :end
              )
            """)
    List<Chambre> findChambresNonReservees(
                    @Param("nomUniversite") String nomUniversite,
                    @Param("type") TypeChambre type,
                    @Param("start") Date start,
                    @Param("end") Date end);
}
