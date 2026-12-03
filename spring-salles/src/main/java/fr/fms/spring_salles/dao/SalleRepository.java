package fr.fms.spring_salles.dao;

import fr.fms.spring_salles.entities.Reservation;
import fr.fms.spring_salles.entities.Salle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface SalleRepository extends JpaRepository<Salle, Long> {

    Salle findById(double id);

    List<Salle> findAllByOrderByIdAsc();

    //TODO Prévoir requête élaborée FinByCreneau (heure début et heure de fin) et/ou par capacité
    //Pour trouver les salles disponibles par créneau
    /*List<Salle> findByReservationsIdAndDateReservationAndHeureDebutBeforeAndHeureFinAfter(
            Long salleId,
            LocalDate date,
            LocalTime heureFin,
            LocalTime heureDebut
    );*/

    //Pour trouver les salles avec une capacité minimum passée en paramètre
    List<Salle> findByCapacityGreaterThanEqual(int capacity);
}
