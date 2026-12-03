package fr.fms.spring_salles;

import fr.fms.spring_salles.entities.Salle;
import fr.fms.spring_salles.services.ReservationService;
import fr.fms.spring_salles.services.SalleService;
import fr.fms.spring_salles.utils.Functions;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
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
    public void afficherMenu() throws Exception {
        String[] menu = {
                "Gestion des salles (ajout, modifier, supprimer)",
                "Effectuer une réservation",
                "Supprimer une réservation ",
                "Afficher les réservations par salle",
                "Afficher les réservations par date",
                "Afficher les salles disponibles par créneau et/ou par capacité",
                "Afficher toutes les salles"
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
                    //Afficher la liste des salles par critères
                    showSallesByForm();
                    System.out.println("Pour continuer, appuyez sur la touche ENTRÉE.");
                    scanner.nextLine();
                    break;
                case 7:
                    //Afficher la liste de toutes les salles
                    showListSalles();
                    System.out.println("Pour continuer, appuyez sur la touche ENTRÉE.");
                    scanner.nextLine();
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
     * Fonction qui affiche la liste des salles en fonction du créneau et/ou de la disponibilité sur une date et créneau donné
     */
    public void showSallesByForm() throws Exception {
        Date search_date = null;
        int search_capacity = 0;
        List<Salle> lstResults = new ArrayList<>();
        //On demande à l'utilisateur s'il cherche pour un créneau précis? si oui , on lui demande date et créneaux
        if (Functions.input_yes_no(scanner,"Recherchez vous une salle pour un créneau précis ? ")) {
            System.out.println("Fonctionnalité non encore développée ");
            //On demande à l'utilisateur pour quelle date il cherche une salle
            search_date = Functions.input_date_fr_exceptions(scanner, "Entrez la date au format jj/MM/aaaa", true);
            //TODO On lui demande l'heure de début dans la plage horaire 8h-18h
            //TODO ajouter contrôle (faire fonction qui demande la saisie d'un créneau horaire, heure début et horaire fin et vérifie
            //si l'heure de fin est bien après l'heure de début!)
            //LocalTime heureDebut = Functions.input_heure(scanner,"Entrez l'heure de début au format HH:mm");
            //LocalTime heureFin = Functions.input_heure(scanner,"Entrez l'heure de fin au format HH:mm");

            ArrayList<LocalTime> tabHours = Functions.inputCreneau(scanner, "Entrez l'heure de début au format HH:mm", "Entrez l'heure de fin au format HH:mm");
            LocalTime heureDebut = tabHours.get(0);
            LocalTime heureFin = tabHours.get(1);
        }

        //On demande à l'utilisateur s'il cherche une salle avec une capacité minimale
        if (Functions.input_yes_no(scanner,"Recherchez vous une salle avec une capacité minimale ? ")) {
            //On lui demande la capacité minimale de la salle (facultatif UNIQUEMENT si il a répondu non pour la date)
            search_capacity = Functions.input_int(scanner, "Capacité minimum de la salle ?", 1);
        }

        //Si search_date ET search_capacity sont renseignés on recherche les deux conditions
        if (search_date!=null && search_capacity!=0){

        //Si search_date seul est renseigné
        }else if (search_date != null){

        //Si search_capacity seul est renseigné on va chercher la liste des salles par capacité
        }else if (search_capacity != 0){
            lstResults = salleService.getSallesByCapacityGreatherThan(search_capacity);
        //Si rien n'est renseigné on affiche toutes les salles
        }else{
            lstResults = salleService.getAllSalles();
        }

        for (Salle s : lstResults) {
            System.out.println("Id : " + s.getId() + " - Nom : " + s.getName() + " - Capacité : " + s.getCapacity() + "\n");
        }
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
