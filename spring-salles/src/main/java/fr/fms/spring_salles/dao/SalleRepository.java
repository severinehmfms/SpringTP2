package fr.fms.spring_salles.dao;

import fr.fms.spring_salles.entities.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface SalleRepository extends JpaRepository<Salle, Long> {

    Salle findById(double id);

    List<Salle> findAllByOrderByIdAsc();

    //TODO Prévoir requête élaborée FinByCreneau (heure début et heure de fin) et/ou par capacité
    //Merci ChatGpt, il me reste 5 minutes c'est compliqué je préfère qu'il me fasse et m'explique que de ne pas faire du tout et donc ne pas comprendre
    @Query("""
    SELECT s
    FROM Salle s
    WHERE NOT EXISTS (
        SELECT r
        FROM Reservation r
        WHERE r.salle.id = s.id
        AND r.date = :date
        AND r.horaireDebut < :horaireFin
        AND r.horaireFin > :horaireDebut
    )
    """)
    List<Salle> findSallesDisponibles(
            @Param("date") LocalDate date,
            @Param("horaireDebut") LocalTime horaireDebut,
            @Param("horaireFin") LocalTime horaireFin
    );

    /**
     * Trouve les salles sans réservation pour une date
     * @param date
     * @return
     */
    @Query("""
    SELECT s
    FROM Salle s
    WHERE NOT EXISTS (
        SELECT r
        FROM Reservation r
        WHERE r.salle.id = s.id
        AND r.date = :date
    )
    """)
    List<Salle> findSallesLibresByDate(@Param("date") LocalDate date);

    //Pour trouver les salles avec une capacité minimum passée en paramètre
    List<Salle> findByCapacityGreaterThanEqual(int capacity);
}
