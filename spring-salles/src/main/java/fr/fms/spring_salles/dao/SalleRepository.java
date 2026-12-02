package fr.fms.spring_salles.dao;

import fr.fms.spring_salles.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalleRepository extends JpaRepository<Reservation, Long> {
    //TODO Prévoir requête élaborée FinByCreneau (heure début et heure de fin) et/ou par capacité

}
