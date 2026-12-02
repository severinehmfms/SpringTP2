package fr.fms.spring_salles.dao;

import fr.fms.spring_salles.entities.Salle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalleRepository extends JpaRepository<Salle, Long> {
    //TODO Prévoir requête élaborée FinByCreneau (heure début et heure de fin) et/ou par capacité

}
