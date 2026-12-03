package fr.fms.spring_salles;

import fr.fms.spring_salles.entities.Salle;
import fr.fms.spring_salles.services.ReservationService;
import fr.fms.spring_salles.services.SalleService;
import fr.fms.spring_salles.utils.Functions;
import org.springframework.stereotype.Component;

import java.util.List;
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

    /**
     * Affiche le menu de la Console d'Administration
     */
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
                    gestionSalles();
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

    /**
     * Fonction qui affiche la liste des salles
     */
    public void showListSalles(){
        for (Salle s : salleService.getAllSalles()) {
            System.out.println("Id : " + s.getId() + " - Nom : " + s.getName() + " - Capacité : " + s.getCapacity() + "\n");
        }
    }

    /**
     * Ajout d'une salle
     */
    public void addSalle(){
        System.out.println("Ajout d'une salle");
        System.out.println("********* Nouvelle salle *********");
        String name = Functions.input_string(scanner, "Nom de la salle", false);
        int capacity = Functions.input_int(scanner,"Capacité de la salle : ", 1);
        //On ajoute l'article en base
        Salle salleToCreate = salleService.addSalle(name, capacity);
    }

    /**
     * Modification d'une salle
     */
    public void updateSalle(){
        System.out.println("Modification d'une salle");
        //Afficher la liste des salles
        showListSalles();
        //On demande à l'utilisateur quel article il souhaite modifier (id)
        List<Long> authorizedIds = salleService.getSallesIdList();
        long idSalle = Functions.input_long(scanner, "Entrez le numéro de la salle parmi ceux cités ci-dessus :", authorizedIds);
        //Demander nouveau nom et nouvelle capacité
        String name = Functions.input_string(scanner, "Nom de la salle", false);
        int capacity = Functions.input_int(scanner,"Capacité de la salle : ", 1);
        //Modifier l'article dans la base
        salleService.updateSalle(idSalle,name,capacity);
    }

    /**
     * Suppression d'une salle
     */
    public void deleteSalle(){
        System.out.println("Suppression d'une salle");
        //Afficher la liste des salles
        showListSalles();
        //On demande à l'utilisateur quel article il souhaite supprimer (id)
        List<Long> authorizedIds = salleService.getSallesIdList();
        long idSalle = Functions.input_long(scanner, "Entrez le numéro de la salle à supprimer parmi ceux cités ci-dessus :", authorizedIds);

        if (Functions.input_yes_no(scanner, "Êtes-vous sûr de vouloir supprimer cette salle ? ")) {
            salleService.deleteSalle(idSalle);
        } else {
            System.out.println("La salle n'a pas été supprimée.");
        }

        /*Salle salle = salleService.getSalleById(idSalle);
        if (salle != null) {
            if (Functions.input_yes_no(scanner, "Êtes-vous sûr de vouloir supprimer cette salle ? ")) {
                salleService.deleteSalle(idSalle);
            } else {
                System.out.println("La salle n'a pas été supprimé.");
            }
        }else{
            System.out.println("Cette salle n'existe pas!");
        }*/
    }

    /**
     * Fonction qui permet de gérer le sous menu de la gestion des salles
     */
    public void gestionSalles(){
        System.out.println("Gestion des salles");
        String[] sousmenu = {
                "Ajouter une salle",
                "Modifier une salle",
                "Supprimer une salle",
        };

        int choice_user = -1;
        while (choice_user != 0) {
            //On demande à l'utilisateur son choix par rapport au menu proposé
            choice_user = Functions.ask_user_choice(scanner, sousmenu, "Retour au menu précédent");
            switch(choice_user) {
                case 1:
                    addSalle();
                    break;
                case 2:
                    updateSalle();
                    break;
                case 3:
                    deleteSalle();
                    break;
                case 0:
                    break;
            }
        }
    }


}
