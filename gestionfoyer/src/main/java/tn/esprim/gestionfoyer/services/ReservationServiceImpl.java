package tn.esprim.gestionfoyer.services;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprim.gestionfoyer.entities.Bloc;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.Etudiant;
import tn.esprim.gestionfoyer.entities.Reservation;
import tn.esprim.gestionfoyer.entities.TypeChambre;
import tn.esprim.gestionfoyer.repositories.BlocRepository;
import tn.esprim.gestionfoyer.repositories.ChambreRepository;
import tn.esprim.gestionfoyer.repositories.EtudiantRepository;
import tn.esprim.gestionfoyer.repositories.ReservationRepository;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {
    private ReservationRepository reservationRepository;
    private BlocRepository blocRepository;
    private ChambreRepository chambreRepository;
    private EtudiantRepository etudiantRepository;

    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }
    public Reservation retrieveReservation(String reservationId) {
        return reservationRepository.findById(reservationId).get();
    }
    public Reservation addReservation(Reservation r) {
        return reservationRepository.save(r);
    }
    public void removeReservation(String reservationId) {
        reservationRepository.deleteById(reservationId);
    }
    public Reservation modifyReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> findByAnneeUniversitaire(Date anneeUniversitaire) {
        return reservationRepository.findByAnneeUniversitaire(anneeUniversitaire);
    }

    @Override
    @Transactional
    public Reservation ajouterReservation(Long idBloc, Long cinEtudiant) {
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new EntityNotFoundException("Bloc introuvable avec l'id : " + idBloc));
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant).stream()
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Étudiant introuvable avec le CIN : " + cinEtudiant));

        Date start = academicYearStart(new Date());
        Date end = nextAcademicYearStart(start);
        List<Reservation> reservations = reservationRepository
                .findByChambre_Bloc_IdBlocAndAnneeUniversitaireGreaterThanEqualAndAnneeUniversitaireLessThanAndEstValideTrue(
                        idBloc, start, end);

        boolean alreadyReserved = reservations.stream()
                .anyMatch(reservation -> reservation.getEtudiants() != null
                        && reservation.getEtudiants().stream()
                        .anyMatch(student -> student.getIdEtudiant() == etudiant.getIdEtudiant()));
        if (alreadyReserved) {
            throw new IllegalStateException("L'étudiant a déjà une réservation dans ce bloc pour cette année universitaire");
        }

        Map<Long, Integer> occupiedPlaces = new HashMap<>();
        for (Reservation reservation : reservations) {
            if (reservation.getEtudiants() != null) {
                occupiedPlaces.merge(reservation.getChambre().getIdChambre(),
                        reservation.getEtudiants().size(), Integer::sum);
            }
        }

        Chambre chambre = chambreRepository.findByBloc_IdBloc(idBloc).stream()
                .filter(candidate -> occupiedPlaces.getOrDefault(candidate.getIdChambre(), 0)
                        < capacite(candidate.getTypeC()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Aucune chambre disponible dans ce bloc"));

        Reservation reservation = new Reservation();
        reservation.setAnneeUniversitaire(start);
        reservation.setEstValide(true);
        reservation.setChambre(chambre);
        reservation.setEtudiants(new ArrayList<>(List.of(etudiant)));
        return reservationRepository.save(reservation);
    }

    @Override
    @Transactional
    public Reservation annulerReservation(Long cinEtudiant) {
        Date start = academicYearStart(new Date());
        Date end = nextAcademicYearStart(start);
        Reservation reservation = reservationRepository
                .findByEtudiants_CinAndAnneeUniversitaireGreaterThanEqualAndAnneeUniversitaireLessThanAndEstValideTrue(
                        cinEtudiant, start, end)
                .stream()
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucune réservation valide trouvée pour le CIN : " + cinEtudiant));

        reservation.getEtudiants().removeIf(student -> student.getCin() == cinEtudiant);
        if (reservation.getEtudiants().isEmpty()) {
            reservation.setEstValide(false);
        }
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            Date anneeUniversitaire, String nomUniversite) {
        Date start = academicYearStart(anneeUniversitaire);
        return reservationRepository.findByAnneeUniversitaireAndNomUniversite(
                start, nextAcademicYearStart(start), nomUniversite);
    }

    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            String nomUniversite, TypeChambre type) {
        Date start = academicYearStart(new Date());
        return chambreRepository.findChambresNonReservees(
                nomUniversite, type, start, nextAcademicYearStart(start));
    }

    private Date academicYearStart(Date date) {
        LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        int year = localDate.getMonthValue() >= 9 ? localDate.getYear() : localDate.getYear() - 1;
        return Date.from(LocalDate.of(year, 9, 1).atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    private Date nextAcademicYearStart(Date start) {
        return Date.from(start.toInstant().atZone(ZoneId.systemDefault())
                .toLocalDate().plusYears(1).atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    private int capacite(TypeChambre type) {
        return switch (type) {
            case SIMPLE -> 1;
            case DOUBLE -> 2;
            case TRIPLE -> 3;
        };
    }
}
