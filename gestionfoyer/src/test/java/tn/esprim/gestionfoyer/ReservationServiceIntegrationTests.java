package tn.esprim.gestionfoyer;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.Bloc;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.Etudiant;
import tn.esprim.gestionfoyer.entities.Foyer;
import tn.esprim.gestionfoyer.entities.Reservation;
import tn.esprim.gestionfoyer.entities.TypeChambre;
import tn.esprim.gestionfoyer.entities.Universite;
import tn.esprim.gestionfoyer.repositories.BlocRepository;
import tn.esprim.gestionfoyer.repositories.ChambreRepository;
import tn.esprim.gestionfoyer.repositories.EtudiantRepository;
import tn.esprim.gestionfoyer.repositories.FoyerRepository;
import tn.esprim.gestionfoyer.repositories.UniversiteRepository;
import tn.esprim.gestionfoyer.services.ReservationServiceImpl;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
class ReservationServiceIntegrationTests {

    @Autowired
    private ReservationServiceImpl reservationService;
    @Autowired
    private BlocRepository blocRepository;
    @Autowired
    private ChambreRepository chambreRepository;
    @Autowired
    private EtudiantRepository etudiantRepository;
    @Autowired
    private FoyerRepository foyerRepository;
    @Autowired
    private UniversiteRepository universiteRepository;

    @Test
    void managesReservationsCapacityAvailabilityAndCancellation() {
        Universite universite = new Universite();
        universite.setNomUniversite("Campus Test");
        Foyer foyer = new Foyer();
        foyer.setNomFoyer("Foyer Test");
        foyerRepository.save(foyer);
        universite.setFoyer(foyer);
        universiteRepository.save(universite);

        Bloc bloc = new Bloc();
        bloc.setNomBloc("Bloc Test");
        bloc.setFoyer(foyer);
        blocRepository.save(bloc);
        Chambre firstRoom = addRoom(bloc, 101);
        addRoom(bloc, 102);

        Etudiant firstStudent = addStudent(12345678);
        Etudiant secondStudent = addStudent(87654321);
        Etudiant thirdStudent = addStudent(11111111);

        Reservation firstReservation = reservationService.ajouterReservation(
                bloc.getIdBloc(), firstStudent.getCin());

        assertTrue(firstReservation.isEstValide());
        assertEquals(firstRoom.getIdChambre(), firstReservation.getChambre().getIdChambre());
        assertEquals(1, reservationService.getChambresNonReserveParNomUniversiteEtTypeChambre(
                "Campus Test", TypeChambre.SIMPLE).size());
        assertEquals(1, reservationService.getReservationParAnneeUniversitaireEtNomUniversite(
                new Date(), "Campus Test").size());
        assertThrows(IllegalStateException.class, () -> reservationService.ajouterReservation(
                bloc.getIdBloc(), firstStudent.getCin()));

        Reservation secondReservation = reservationService.ajouterReservation(
                bloc.getIdBloc(), secondStudent.getCin());
        assertThrows(IllegalStateException.class, () -> reservationService.ajouterReservation(
                bloc.getIdBloc(), thirdStudent.getCin()));

        Reservation cancelled = reservationService.annulerReservation(firstStudent.getCin());
        assertFalse(cancelled.isEstValide());
        assertTrue(reservationService.ajouterReservation(
                bloc.getIdBloc(), thirdStudent.getCin()).isEstValide());
        assertEquals(0, reservationService.getChambresNonReserveParNomUniversiteEtTypeChambre(
                "Campus Test", TypeChambre.SIMPLE).size());
        assertTrue(secondReservation.isEstValide());
    }

    private Chambre addRoom(Bloc bloc, long number) {
        Chambre chambre = new Chambre();
        chambre.setNumeroChambre(number);
        chambre.setTypeC(TypeChambre.SIMPLE);
        chambre.setBloc(bloc);
        return chambreRepository.save(chambre);
    }

    private Etudiant addStudent(long cin) {
        Etudiant etudiant = new Etudiant();
        etudiant.setCin(cin);
        etudiant.setNom("Étudiant");
        etudiant.setPrenom("Test");
        return etudiantRepository.save(etudiant);
    }
}
