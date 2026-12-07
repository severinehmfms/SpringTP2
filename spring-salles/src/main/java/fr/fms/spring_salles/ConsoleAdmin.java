package fr.fms.spring_salles;

import fr.fms.spring_salles.entities.Reservation;
import fr.fms.spring_salles.entities.Salle;
import fr.fms.spring_salles.exceptions.HourBeginAndEndException;
import fr.fms.spring_salles.services.ReservationService;
import fr.fms.spring_salles.services.SalleService;
import fr.fms.spring_salles.utils.Functions;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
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
     * @param salleService : Service
     * @param reservationService : Service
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
                "Afficher les réservations (par salle ou par date)",
                "Afficher les salles (tout ou par créneau et/ou par capacité)"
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
                    //Afficher les réservations (par salle, ou par date)
                    showReservationsByForm();
                    break;
                case 3:
                    //Afficher la liste des salles (tout, ou par critères)
                    showSallesByForm();
                    /*System.out.println("Pour continuer, appuyez sur la touche ENTRÉE.");
                    scanner.nextLine();*/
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
     * Fonction pour effectuer une réservation (qui sera appelée de la page avec l'affichage des salles)
     */
    public void addReservation(long idSalle) throws HourBeginAndEndException {
        System.out.println("Effectuer une réservation");
        LocalDate date = Functions.input_local_date(scanner, "Entrez la date au format jj/MM/aaaa", true);
        //On lui demande l'heure de début dans la plage horaire 8h-18h
        ArrayList<LocalTime> tabHours = Functions.inputCreneau(scanner,
                "Entrez l'heure de début au format HH:mm, entre 8h et 18h",
                "Entrez l'heure de fin au format HH:mm, entre 8h et 18h");
        LocalTime heureDebut = tabHours.get(0);
        LocalTime heureFin = tabHours.get(1);

        //On vérifie si la salle est libre pour ce créneau
        if (reservationService.isSalleFree(idSalle, date, heureDebut, heureFin)){
            //On ajoute la réservation dans la base
            reservationService.addReservation(date, heureDebut, heureFin, idSalle);
        }else{
            System.out.println("Cette salle n'est pas disponible pendant ce créneau, merci d'effectuer une autre demande!");
        }
    }

    /**
     * Fonction pour effectuer une réservation (qui sera appelée de la page avec l'affichage des salles)
     */
    public void deleteReservation(long idReservation){
        System.out.println("Supprimer une réservation");
        //On demande confirmation
        if (Functions.input_yes_no(scanner, "Êtes-vous sur de vouloir supprimer la réservation n°"+idReservation+"?")){
            //Si confirmation on supprimer la réservation
            reservationService.deleteReservation(idReservation);
        }
    }

    /**
     * Afficher les réservations (par salle, ou par date)
     */
    public void showReservationsByForm() throws Exception {
        System.out.println("Affichage de la liste des réservations");
        long idSalle;
        List<Reservation> lstReservations = null;
        int choice = Functions.input_int(scanner, "Affichage par salle tapez 1, Affichage par date tapez 2", 1, 2);
        if (choice ==1){
            //Choix de la salle par l'utilisateur
            List<Salle> listSalles = salleService.getAllSalles();
            showLstSalles(listSalles, "Choix de la salle");
            List<Long> authorizedIds = salleService.getSallesIdList(listSalles);
            idSalle = Functions.input_long(scanner, "Entrez le numéro de la salle parmi ceux cités ci-dessus :", authorizedIds);
            Salle salle = salleService.getSalleById(idSalle);
            lstReservations = reservationService.getAllBySalle(salle);
        }else{
            //Choix de la date par l'utilisateur
            LocalDate dateChoice = Functions.input_local_date(scanner,"Entrez la date de la réservation au format jj/mm/aaaa",false);
            lstReservations = reservationService.getAllByDate(dateChoice);
        }

        //Affichage des réservations
        showLstReservations(lstReservations,"Liste des réservations");
        /*for (Reservation r : lstReservations) {
            System.out.println("Id : " + r.getId() + " - Date : " + r.getDate() + " - Salle : " + r.getSalle().getName() + " - Horaire : de " + r.getHoraireDebut() + " à " + r.getHoraireFin() + "\n");
        }*/

        //Sous menu et attente action de l'utilisateur
        waitActionDelForUser(lstReservations);
    }

    /**
     * Méthode qui permet dans la liste des réservations de demander à l'utilisateur d'effectuer une action, de récupérer l'action et de l'effectuer
     * @param lstReservations
     */
    public void waitActionDelForUser(List<Reservation> lstReservations){
        boolean is_valid_input = false;

        while (!is_valid_input) {
            String prompt = "MENU : Touche entrée pour revenir au menu précédent - DEL <idReservation> pour supprimer la réservation";
            String actionUser = Functions.input_string(scanner, prompt, true);
            //On récupère la liste des ids autorisés à la saisie
            List<Long> authorized_ids = reservationService.getReservationIdList(lstReservations);
            if (actionUser.toUpperCase().startsWith("DEL ")) {
                //On récupère la valeur de l'id de la réservation à supprimer
                String idToSupStr = actionUser.substring(4).trim();
                try {
                    long idToSup = Long.parseLong(idToSupStr);

                    if (!authorized_ids.contains(idToSup)) {
                        System.out.println("ERREUR - Cet ID n'existe pas dans la liste des réservations ci-dessus. Veuillez renouveler votre demande depuis le début.");
                    } else {
                        is_valid_input = true;

                        //On supprime la réservation
                        deleteReservation(idToSup);
                        //TODO Avec spring comment s'assurer que c'est bien fait?
                        System.out.println("La suppression de la réservation a été effectuée.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("ERREUR - Saisie invalide.");
                }
            //Si la saisie est n'importe quoi d'autre on retourne au menu précédent
            }else{
                is_valid_input = true;
            }
        }
    }

    /**
     * Fonction qui affiche la liste des salles en fonction de la capacité et/ou de la disponibilité sur une date et créneau donné
     */
    public void showSallesByForm() throws Exception {
        LocalDate search_date = null;
        LocalTime heureDebut = null;
        LocalTime heureFin = null;
        int search_capacity = 0;
        List<Salle> lstResults = new ArrayList<>();
        //On demande à l'utilisateur s'il cherche pour un créneau précis? si oui , on lui demande date et créneaux
        if (Functions.input_yes_no(scanner,"Recherchez vous une salle pour un créneau précis ? ")) {
            //On demande à l'utilisateur pour quelle date il cherche une salle
            search_date = Functions.input_local_date(scanner, "Entrez la date au format jj/MM/aaaa", true);
            //On lui demande l'heure de début dans la plage horaire 8h-18h
            ArrayList<LocalTime> tabHours = Functions.inputCreneau(scanner,
                    "Entrez l'heure de début au format HH:mm, entre 8h et 18h",
                    "Entrez l'heure de fin au format HH:mm, entre 8h et 18h");
            heureDebut = tabHours.get(0);
            heureFin = tabHours.get(1);
        }

        //On demande à l'utilisateur s'il cherche une salle avec une capacité minimale
        if (Functions.input_yes_no(scanner,"Recherchez vous une salle avec une capacité minimale ? ")) {
            //On lui demande la capacité minimale de la salle (facultatif UNIQUEMENT si il a répondu non pour la date)
            search_capacity = Functions.input_int(scanner, "Capacité minimum de la salle ?", 1);
        }

        //Si search_date ET search_capacity sont renseignés on recherche les deux conditions
        // à savoir une salle disponible TOUTE la journée qui sont disponibles pour la date et le créneau demandé ET une capacité minimale
        if (search_date!=null && search_capacity!=0){
            lstResults = salleService.getSallesDisponiblesAndCapacity(search_date, heureDebut, heureFin, search_capacity);
        //Si search_date seul est renseigné on va chercher les salles qui sont disponibles pour la date et le créneau demandé
        }else if (search_date != null){
            lstResults = salleService.getSallesDisponibles(search_date, heureDebut, heureFin);
        //Si search_capacity seul est renseigné on va chercher la liste des salles par capacité
        }else if (search_capacity != 0){
            lstResults = salleService.getSallesByCapacityGreatherThan(search_capacity);
        //Si rien n'est renseigné on affiche toutes les salles
        }else{
            lstResults = salleService.getAllSalles();
        }

        if (lstResults.isEmpty()){
            System.out.println("Aucune salle ne correspond à la recherche");
        }

        //Affichage des salles
        showLstSalles(lstResults,"Liste des salles");
        /*for (Salle s : lstResults) {
            System.out.println("Id : " + s.getId() + " - Nom : " + s.getName() + " - Capacité : " + s.getCapacity() + "\n");
        }*/

        //Sous menu et attente action de l'utilisateur
        waitActionReserveForUser(lstResults);
    }

    /**
     * Méthode qui permet dans la liste des salles de demander à l'utilisateur d'effectuer une action, de récupérer l'action et de l'effectuer
     * @param lstResults
     */
    public void waitActionReserveForUser(List<Salle> lstResults){
        boolean is_valid_input = false;

        while (!is_valid_input) {
            String prompt = "MENU : Touche entrée pour revenir au menu précédent - RES <idSalle> pour réserver la salle";
            String actionUser = Functions.input_string(scanner, prompt, true);
            //On récupère la liste des ids autorisés à la saisie
            List<Long> authorized_ids = salleService.getSallesIdList(lstResults);
            if (actionUser.toUpperCase().startsWith("RES ")) {
                //On récupère la valeur de l'id de la salle à réserver
                String idToResStr = actionUser.substring(4).trim();
                try {
                    long idToRes = Long.parseLong(idToResStr);

                    if (!authorized_ids.contains(idToRes)) {
                        System.out.println("ERREUR - Cet ID n'existe pas dans la liste des réservations ci-dessus. Veuillez renouveler votre demande depuis le début.");
                    } else {
                        is_valid_input = true;

                        //On va effectuer la réservation pour cette salle
                        addReservation(idToRes);
                    }

                } catch (NumberFormatException e) {
                    System.out.println("ERREUR - Saisie invalide.");
                } catch (HourBeginAndEndException e) {
                    throw new RuntimeException(e);
                }
                //Si la saisie est n'importe quoi d'autre on retourne au menu précédent
            }else{
                is_valid_input = true;
            }
        }
    }

    /**
     * Fonction qui affiche proprement une liste des salles passée en paramètre
     */
    public void showLstSalles(List<Salle> listSalles, String titre){
        if (!titre.equals("")) System.out.println("\n" + titre);
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-30s %-10s %n", "Identifiant", "Nom", "Capacité");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------");

        for (Salle salle : listSalles) {
            //System.out.println("Id : " + salle.getId() + " - Nom : " + salle.getName() + " - Capacité : " + salle.getCapacity() + "\n");
            System.out.printf("%-10s %-30s %-10s %n",
                    salle.getId(),
                    salle.getName(),
                    salle.getCapacity()
            );
        }
    }

    /**
     * Fonction qui affiche proprement une liste des salles passée en paramètre
     */
    public void showLstReservations(List<Reservation> listReservations, String titre){
        if (!titre.equals("")) System.out.println("\n" + titre);
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-30s %-30s %-30s %n", "Identifiant", "Date", "Créneau horaire", "Nom de la salle");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------");

        for (Reservation reservation : listReservations) {
            System.out.printf("%-10s %-30s %-30s %-30s %n",
                    reservation.getId(),
                    reservation.getDate(),
                    reservation.getHoraireDebut() + " à " + reservation.getHoraireFin(),
                    reservation.getSalle().getName()
            );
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
        List<Salle> lstSalles = salleService.getAllSalles();
        showLstSalles(lstSalles,"Choix de la salle à modifier");
        //On demande à l'utilisateur quel salle il souhaite modifier (id)
        List<Long> authorizedIds = salleService.getSallesIdList(lstSalles);
        long idSalle = Functions.input_long(scanner, "Entrez le numéro de la salle parmi ceux cités ci-dessus :", authorizedIds);
        //Demander nouveau nom et nouvelle capacité
        String name = Functions.input_string(scanner, "Nom de la salle", false);
        int capacity = Functions.input_int(scanner,"Capacité de la salle : ", 1);
        //Modifier la salle dans la base
        salleService.updateSalle(idSalle,name,capacity);
    }

    /**
     * Suppression d'une salle
     */
    public void deleteSalle(){
        System.out.println("Suppression d'une salle");
        //Afficher la liste des salles
        List<Salle> lstSalles = salleService.getAllSalles();
        showLstSalles(lstSalles, "Choix de la salle à supprimer");
        //On demande à l'utilisateur quel article il souhaite supprimer (id)
        List<Long> authorizedIds = salleService.getSallesIdList(lstSalles);
        long idSalle = Functions.input_long(scanner, "Entrez le numéro de la salle à supprimer parmi ceux cités ci-dessus :", authorizedIds);

        if (Functions.input_yes_no(scanner, "Êtes-vous sûr de vouloir supprimer cette salle ? ")) {
            salleService.deleteSalle(idSalle);
        } else {
            System.out.println("La salle n'a pas été supprimée.");
        }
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
