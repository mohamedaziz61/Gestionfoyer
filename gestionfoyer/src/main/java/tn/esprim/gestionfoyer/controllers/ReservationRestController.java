package tn.esprim.gestionfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.entities.Reservation;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.services.ReservationServiceImpl;
import tn.esprim.gestionfoyer.entities.TypeChambre;

import java.util.List;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
@Tag(name = "Gestion des réservations")
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationRestController {
    private ReservationServiceImpl reservationServiceImpl;

    // http://localhost:8089/tpfoyer/reservation/retrieve-all-reservations
    @Operation(description = "recupere tous les reservations")
    @GetMapping("/retrieve-all-reservations")
    public List<Reservation> getReservations() {
        return reservationServiceImpl.retrieveAllReservations();
    }

    // http://localhost:8089/tpfoyer/reservation/retrieve-reservation/{reservation-id}
    @Operation(description = "recupere un reservation par son id")
    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") String reservationId) {
        return reservationServiceImpl.retrieveReservation(reservationId);
    }

    // http://localhost:8089/tpfoyer/reservation/add-reservation
    @Operation(description = "ajoute un reservation")
    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation r) {
        return reservationServiceImpl.addReservation(r);
    }

    // http://localhost:8089/tpfoyer/reservation/remove-reservation/{reservation-id}
    @Operation(description = "supprime un reservation par son id")
    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") String reservationId) {
        reservationServiceImpl.removeReservation(reservationId);
    }

    // http://localhost:8089/tpfoyer/reservation/modify-reservation
    @Operation(description = "modifie un reservation")

    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation r) {
        return reservationServiceImpl.modifyReservation(r);
    }

    @Operation(description = "Annuler la réservation active d'un étudiant")
    @PutMapping("/annuler/{cin}")
    public Reservation annulerReservation(@PathVariable("cin") Long cin) {
        return reservationServiceImpl.annulerReservation(cin);
    }

    @Operation(description = "Récupérer les réservations d'une année universitaire et d'une université")
    @GetMapping("/par-annee")
    public List<Reservation> getReservationsParAnneeEtUniversite(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date date,
            @RequestParam("universite") String nomUniversite) {
        return reservationServiceImpl.getReservationParAnneeUniversitaireEtNomUniversite(date, nomUniversite);
    }

    @Operation(description = "Lister les chambres libres pour une université et un type")
    @GetMapping("/chambres-libres")
    public List<Chambre> getChambresLibres(
            @RequestParam("universite") String nomUniversite,
            @RequestParam("type") TypeChambre type) {
        return reservationServiceImpl.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, type);
    }

    @Operation(description = "Réserver une chambre du bloc pour un étudiant")
    @PostMapping("/ajouter/{idBloc}/{cin}")
    public Reservation ajouterReservation(
            @PathVariable("idBloc") Long idBloc, @PathVariable("cin") Long cin) {
        return reservationServiceImpl.ajouterReservation(idBloc, cin);
    }
}
