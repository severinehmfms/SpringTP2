package fr.fms.spring_salles;

import fr.fms.spring_salles.dao.ReservationRepository;
import fr.fms.spring_salles.dao.SalleRepository;
import fr.fms.spring_salles.entities.Salle;
import fr.fms.spring_salles.services.ReservationService;
import fr.fms.spring_salles.services.SalleService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringSallesApplication implements CommandLineRunner {

	//Repository au cas ou
	private final SalleRepository salleRepository;
	private final ReservationRepository reservationRepository;

	//Services
	private final SalleService salleService;
	private final ReservationService reservationService;

	//ConsoleAdmin
	private final ConsoleAdmin consoleAdmin;

    public SpringSallesApplication(SalleRepository salleRepository, ReservationRepository reservationRepository, SalleService salleService, ReservationService reservationService, ConsoleAdmin consoleAdmin) {
        this.salleRepository = salleRepository;
        this.reservationRepository = reservationRepository;
        this.salleService = salleService;
        this.reservationService = reservationService;
        this.consoleAdmin = consoleAdmin;
    }


    public static void main(String[] args) {
		SpringApplication.run(SpringSallesApplication.class, args);
	}

	/**
	 * Initialisation des données
	 */
	public void initialisationData() {
		//Initialisation des salles
		Salle salle1 = salleRepository.save(new Salle("Soleil",15));
		Salle salle2 = salleRepository.save(new Salle("Nuage",10));
		Salle salle3 = salleRepository.save(new Salle("Foudre",8));
	}

	@Override
	public void run(String... args) throws Exception {
		//Initialisation des données sur les salles
		initialisationData();
		//TODO Appel de la console d'administration
		consoleAdmin.afficherMenu();
	}

}
