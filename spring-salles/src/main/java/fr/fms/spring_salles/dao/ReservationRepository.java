package fr.fms.spring_salles.dao;

import fr.fms.spring_salles.entities.Reservation;
import fr.fms.spring_salles.entities.Salle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    //Pour trouver toutes les réservations par date
    Optional<Reservation> findAllByDate(LocalDate date);

    //Pour trouver toutes les réservations par salle
    //List<Reservation> findAllBySalle(Salle salle);



    //Pour trouver toutes les réservations
    // Par salle id
    // ET date réservation
    // ET heure début avant telle heure
    // ET heure de fin après telle heure
    /*List<Reservation> findBySalleIdAndDateReservationAndHeureDebutBeforeAndHeureFinAfter(
            Long salleId,
            LocalDate date,
            LocalTime heureFin,
            LocalTime heureDebut
    );*/


}
