package fr.fms.spring_salles;

import fr.fms.spring_salles.services.ReservationService;
import fr.fms.spring_salles.services.SalleService;
import fr.fms.spring_salles.utils.Functions;
import org.springframework.stereotype.Component;

import java.util.Scanner;

//@Component : indique à Spring que ConsoleMenu doit être créé et géré par Spring.
@Component
public class ConsoleAdmin {
    //Services
    private final SalleService salleService;
    private final ReservationService reservationService;

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Constructeur avec les injections de dépendances
     * @param salleService
     * @param reservationService
     */
    public ConsoleAdmin(SalleService salleService, ReservationService reservationService) {
        this.salleService = salleService;
        this.reservationService = reservationService;
    }

    public void afficherMenu() {
        String[] menu = {
                "Gestion des salles (ajout, modifier, supprimer)",
                "Effectuer une réservation",
                "Supprimer une réservation ",
                "Afficher les réservations par salle",
                "Afficher les réservations par date",
                "Afficher les salles disponibles par créneau et/ou par capacité"
        };

        int choice_user = -1;
        while (choice_user != 0) {
            //On demande à l'utilisateur son choix par rapport au menu proposé
            choice_user = Functions.ask_user_choice(scanner, menu);
            switch(choice_user) {
                case 1:
                    //Gestion des salles (ajout, modifier, supprimer)
                    System.out.println("Fonctionnalité non implémentée");
                    break;
                case 2:
                    //Effectuer une réservation
                    System.out.println("Fonctionnalité non implémentée");
                    break;
                case 3:
                    System.out.println("Fonctionnalité non implémentée");
                    break;
                case 4:
                    System.out.println("Fonctionnalité non implémentée");
                    break;
                case 5:
                    System.out.println("Fonctionnalité non implémentée");
                    break;
                case 6:
                    System.out.println("Fonctionnalité non implémentée");
                    break;
                case 0:
                    System.out.println("Au-revoir et à bientôt !");
                    break;
            }
        }
        //On referme le scanner
        scanner.close();
    }

}
