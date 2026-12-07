package fr.fms.spring_salles.dao;

import fr.fms.spring_salles.entities.Reservation;
import fr.fms.spring_salles.entities.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    Reservation findById(double id);

    //Pour trouver toutes les réservations par date
    List<Reservation> findAllByDate(LocalDate date);

    //Pour trouver toutes les réservations par salle
    List<Reservation> findAllBySalle(Salle salle);

    //Pour trouver si une réservation existe avec cette salle id, cette date, heure début moins que, et heure fin plus que
    // (merci chatgpt pour le coup j'avais du mal...)
    //On recherche une réservation qui respecte ces conditions :
    //- Même salle (SalleId)
    //- Même date
    //- Heure de début existante inférieure à la nouvelle heure de fin
    //- Heure de fin existante supérieure à la nouvelle heure de début
    boolean existsBySalleIdAndDateAndHoraireDebutLessThanAndHoraireFinGreaterThan(
            long idSalle,
            LocalDate date,
            LocalTime heureFin,
            LocalTime heureDebut
    );

    @Query("""
    SELECT COUNT(r)
    FROM Reservation r
    WHERE r.salle.id = :idSalle
    AND r.date = :date
    AND r.horaireDebut < :horaireFin
    AND r.horaireFin > :horaireDebut
""")
    long countReservationsChevauchantes(
            @Param("idSalle") long idSalle,
            @Param("date") LocalDate date,
            @Param("horaireFin") LocalTime horaireFin,
            @Param("horaireDebut") LocalTime horaireDebut
    );

    //Pour trouver les salles libres pour une date ET une capacité demandées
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
