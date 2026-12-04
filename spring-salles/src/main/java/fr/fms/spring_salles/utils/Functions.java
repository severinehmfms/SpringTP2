package fr.fms.spring_salles.utils;

import fr.fms.spring_salles.exceptions.HourBeginAndEndException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Fonctions génériques
 */
public class Functions {

    /**
     * Fonction qui va afficher le menu proposé à l'utilisateur (en paramètre)
     * @param scanner (Scanner)
     * @param menu (String[])
     * @param messageSortie (String)
     * @return la saisie de l'utilisateur (int)
     */
    public static int ask_user_choice(Scanner scanner, String[] menu, String messageSortie) {
        //On récupère le tableau correspondant au menu en paramètre et on construit la chaine qui va bien
        String menuStr = "\nMENU :\n";
        menuStr += 0 + ": "+messageSortie+" \n";
        for (int i = 0; i < menu.length; i++) {
            menuStr += i+1 + ": " + menu[i] + "\n";
        }

        //On récupère la saisie de l'utilisateur entre 0 et la taille du menu
        int choiceInt = Functions.input_int(scanner, menuStr, 0, menu.length);
        return choiceInt;
    }

    /**
     * Fonction qui va afficher le menu proposé à l'utilisateur (en paramètre) avec Quitter comme message de sortie par défaut
     * @param scanner
     * @param menu
     * @return
     */
    public static int ask_user_choice(Scanner scanner, String[] menu) {
        String messageSortie = "QUITTER";
        return ask_user_choice(scanner,menu,messageSortie);
    }


    /**
     * Surcharge de la méthode input_int pour ne pas rentrer de valeur minimum et maximum
     * @param prompt
     * @return
     */
    public static int input_int(Scanner scanner, String prompt) {
        return input_int(scanner, prompt, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /**
     *  Surcharge de la méthode pour ne pas rentrer de valeur maximum
     * @param prompt
     * @param min_val
     * @return
     */
    public static int input_int(Scanner scanner, String prompt, int min_val) {
        return input_int(scanner, prompt, min_val, Integer.MAX_VALUE);
    }

    /**
     * Fonction générique pour faire saisir à l'utilisateur un int entre min_val et max_val
     * @param prompt
     * @param min_val
     * @param max_val
     * @return
     */
    public static int input_int(Scanner scanner, String prompt, int min_val, int max_val) {
        int input_int_user = 0;
        boolean is_valid_input = false;
        while (!is_valid_input) {
            System.out.println(prompt);
            String input_user = scanner.nextLine();

            if (! input_user.matches("\\d+")) {
                System.out.println("ERREUR - Vous devez saisir un entier.");
            } else {
                input_int_user = Integer.parseInt(input_user);

                if (input_int_user < min_val || input_int_user > max_val) {
                    System.out.println("ERREUR - La saisie doit être comprise entre " + min_val + " et " + max_val);
                } else {
                    is_valid_input = true;
                }
            }
        }
        return input_int_user;
    }

    public static int input_int(Scanner scanner, String prompt, List<Integer> authorized_ids) {

        int input_int_user = 0;
        boolean is_valid_input = false;

        while (!is_valid_input) {
            System.out.println(prompt);
            String input_user = scanner.nextLine();

            if (!input_user.matches("\\d+")) {
                System.out.println("ERREUR - Vous devez saisir un entier.");

            } else {
                input_int_user = Integer.parseInt(input_user);

                if (!authorized_ids.contains(input_int_user)) {
                    System.out.println("ERREUR - Cet ID n'existe pas dans la liste.");

                } else {
                    is_valid_input = true;
                }
            }
        }

        return input_int_user;
    }

    public static long input_long(Scanner scanner, String prompt, List<Long> authorized_ids) {

        long input_long_user = 0;
        boolean is_valid_input = false;

        while (!is_valid_input) {
            System.out.println(prompt);
            String input_user = scanner.nextLine();

            if (!input_user.matches("\\d+")) {
                System.out.println("ERREUR - Vous devez saisir un entier.");

            } else {
                try {
                    input_long_user = Long.parseLong(input_user);

                    if (!authorized_ids.contains(input_long_user)) {
                        System.out.println("ERREUR - Cet ID n'existe pas dans la liste.");
                    } else {
                        is_valid_input = true;
                    }

                } catch (NumberFormatException e) {
                    System.out.println("ERREUR - Le nombre saisi est trop grand.");
                }
            }
        }

        return input_long_user;
    }

    /**
     * Surcharge de la méthode input_double pour ne pas rentrer de valeur minimum et maximum
     * Double.MIN_VALUE représente la plus petite valeur positive strictement supérieure à zéro qu’un double peut stocker
     * @param prompt
     * @return
     */
    public static double input_double(Scanner scanner, String prompt) {
        return input_double(scanner, prompt, Double.MIN_VALUE, Double.MAX_VALUE);
    }

    /**
     * Fonction générique pour faire saisir à l'utilisateur un int entre min_val et max_val
     * @param prompt
     * @param min_val
     * @param max_val
     * @return
     */
    public static double input_double(Scanner scanner, String prompt, double min_val, double max_val) {
        double input_double_user = 0;
        boolean is_valid_input = false;
        while (!is_valid_input) {
            System.out.println(prompt);
            String input_user = scanner.nextLine();

            //On remplace les virgules par des points
            input_user = input_user.trim().replace(',', '.');

            //On vérifie si le format de saisie correspond à un double
            if (! input_user.matches("\\d+(\\.\\d+)?")) {
                System.out.println("ERREUR - Vous devez saisir un nombre décimal.");
            } else {
                input_double_user = Double.parseDouble(input_user);

                if (input_double_user < min_val || input_double_user > max_val) {
                    System.out.println("ERREUR - La saisie doit être comprise entre " + min_val + " et " + max_val);
                } else {
                    is_valid_input = true;
                }
            }
        }
        return input_double_user;
    }

    public static LocalDate input_date_fr(Scanner scanner, String prompt) {
        LocalDate date = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
        boolean is_valid_input = false;
        while (!is_valid_input) {
            System.out.println(prompt);
            String input_user = scanner.nextLine();

            input_user = input_user.trim();

            // Vérification du format dd/MM/yyyy
            if (!input_user.matches("\\d{2}/\\d{2}/\\d{4}")) {
                System.out.println("ERREUR - La saisie doit être une date au format dd/MM/yyyy.");
            }else {
                try {
                    date = LocalDate.parse(input_user, formatter);
                    is_valid_input = true;
                } catch (DateTimeParseException e) {
                    System.out.println("ERREUR - Date inexistante. Veuillez saisir une date existante.");
                }
            }
        }
        return date;
    }

    //Fonction input_date modifiée pour l'exercice 2.2 Java avancée (qui renvoie un Java.Util.Date)
    public static Date input_date_fr_exceptions(Scanner scanner, String prompt, boolean future) throws Exception{

        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

        //setLenient à false dit à SimpleDateFormat de ne pas être tolérant
        formatter.setLenient(false);

        Date date = null;
        boolean isValid = false;

        // On récupère aujourd'hui à minuit pour ignorer l'heure
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);

        Date aujourdHui = cal.getTime();

        while (!isValid) {

            try {
                System.out.println(prompt);
                String dateSaisie = scanner.nextLine().trim();

                // Vérification du format
                if (!dateSaisie.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    throw new ParseException(
                            "Format attendu : dd/MM/yyyy", 0
                    );
                }

                // Conversion en Date
                date = formatter.parse(dateSaisie);

                // Vérification de la date si future = true
                if (future && date.before(aujourdHui)) {
                    throw new ParseException(
                            "La date ne peut pas être déjà passée", 0
                    );
                }
                isValid = true;

            } catch (ParseException e) {
                System.out.println("ERREUR : " + e.getMessage());
            }
        }
        return date;
    }

    /**
     * Fonction de saisie d'une date mais cette fois en sortie un LocalDate
     * @param scanner
     * @param prompt
     * @param future
     * @return
     */
    public static LocalDate input_local_date(Scanner scanner, String prompt, boolean future) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);

        LocalDate date = null;
        boolean isValid = false;

        // On récupère la date du jour
        LocalDate aujourdHui = LocalDate.now();

        while (!isValid) {

            try {
                System.out.println(prompt);
                String dateSaisie = scanner.nextLine().trim();

                // Vérification du format
                if (!dateSaisie.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    throw new DateTimeParseException(
                            "Format attendu : dd/MM/yyyy", dateSaisie, 0
                    );
                }

                // Conversion en LocalDate
                date = LocalDate.parse(dateSaisie, formatter);

                // Vérification de la date si future = true
                if (future && date.isBefore(aujourdHui)) {
                    throw new DateTimeParseException(
                            "La date ne peut pas être déjà passée",
                            dateSaisie, 0
                    );
                }

                isValid = true;

            } catch (DateTimeParseException e) {
                System.out.println("ERREUR : " + e.getMessage());
            }
        }

        return date;
    }


    /**
     * Fonction qui retourne un créneau horaire
     * @param scanner
     * @param promptBegin
     * @param promptEnd
     * @return  ArrayList<LocalTime> tableau contenant en 1ere position l'horaire de début et en 2ème position l'horaire de fin
     */
    public static ArrayList<LocalTime> inputCreneau(Scanner scanner, String promptBegin, String promptEnd) throws HourBeginAndEndException {
        //Plage horaire autorisée (possible mettre dans les paramètres si besoin)
        LocalTime minHour = LocalTime.of(8, 0);
        LocalTime maxHour = LocalTime.of(18, 0);
        //

        ArrayList<LocalTime> creneau = new ArrayList<>();
        LocalTime hourBegin = null;
        LocalTime hourEnd = null;
        boolean isValid = false;
        while (!isValid) {
            try {
                //On récupère l'heure de début
                hourBegin = input_heure(scanner, promptBegin);
                //On récupère l'heure de fin
                hourEnd = input_heure(scanner, promptEnd);

                // On vérifie que les heures sont comprises entre 8h et 18h
                if (hourBegin.isBefore(minHour) || hourEnd.isAfter(maxHour)) {
                    throw new HourBeginAndEndException("Le créneau doit être compris entre 8h et 18h");
                }

                //On contrôle si l'heure de début est après l'heure de fin on retourne une exception
                if (hourBegin.isAfter(hourEnd)) {
                    throw new HourBeginAndEndException("L'heure de fin doit obligatoirement être après l'heure de début");
                }

                creneau.add(hourBegin);
                creneau.add(hourEnd);
                isValid = true;

            } catch (HourBeginAndEndException e) {
                e.printStackTrace();
            }
        }
        return creneau;
    }

    /**
     * Fonction qui permet de demander à l'utilisateur de saisir une heure "Saisissez une heure (HH:mm) : "
     *
     *
     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm");
     LocalTime heure = LocalTime.parse(saisie, formatter);
     */
    public static LocalTime input_heure(Scanner scanner, String prompt){
        LocalTime heure = null;
        boolean isValid = false;
        while (!isValid) {
            try {
                System.out.println(prompt);

                String input_user = scanner.nextLine().trim();
                //heure = LocalTime.parse(input_user);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm");  //Pour autoriser 8:30 par exemple (et ne pas devoir mettre 08:30)
                heure = LocalTime.parse(input_user, formatter);

                isValid = true;

            } catch (DateTimeParseException e) {
                e.printStackTrace();
                System.out.println(
                        "ERREUR - La saisie doit être une heure valide au format HH:mm"
                );
            }
        }
        return heure;
    }

    /**
     * Fonction qui permet de demander une saisie à l'utilisateur
     * prompt = Prompt qui demande à l'utilisateur de saisir
     */
    public static String input_string(Scanner scanner, String prompt) {
        boolean is_input_ok = false;
        String input_user = "";
        while (!is_input_ok) {
            System.out.println(prompt);
            input_user = scanner.nextLine();

            if (input_user.trim().isEmpty()) {
                System.out.println("ERREUR - La saisie ne peut pas être à vide");
                is_input_ok = false;
            }else {
                is_input_ok = true;
            }
        }
        return input_user;
    }

    /**
     * Fonction qui permet de demander une saisie à l'utilisateur
     * @param scanner
     * @param prompt
     * @param isEmptyAutorise : true si on accepte une chaine vide
     * @return
     */
    public static String input_string(Scanner scanner, String prompt, boolean isEmptyAutorise) {
        boolean is_input_ok = false;
        String input_user = "";
        while (!is_input_ok) {
            System.out.println(prompt);
            input_user = scanner.nextLine();

            if (!isEmptyAutorise && input_user.trim().isEmpty()) {
                System.out.println("ERREUR - La saisie ne peut pas être à vide");
                is_input_ok = false;
            }else {
                is_input_ok = true;
            }
        }
        return input_user;
    }

    /**
     * Fonction qui permet de demander une saisie parmi des commandes autorisées
     * @param scanner
     * @param prompt
     * @param authorizedCommands : tableau des commandes autorisées
     * @return
     */
    /**
     * Fonction qui permet de demander une saisie parmi des commandes autorisées
     * ATTENTION Gère un cas particulier donc finalement pas très propre faut revoir pour éviter des cas particuliers dans une fonction générique!
     * @param scanner
     * @param prompt
     * @param authorizedCommands : tableau des commandes autorisées
     * @return
     */
    public static String input_string(Scanner scanner, String prompt, String[] authorizedCommands) {
        boolean is_input_ok = false;
        String input_user = "";

        while (!is_input_ok) {
            System.out.println(prompt);
            input_user = scanner.nextLine().trim().toUpperCase();

            // Cas particulier de la commande PAGE suivie d'un numéro
            if (input_user.startsWith("PAGE ")) {
                String pageNumber = input_user.substring(5).trim();

                try {
                    int page = Integer.parseInt(pageNumber);

                    if (page > 0) {
                        is_input_ok = true;
                    } else {
                        System.out.println("ERREUR - Le numéro de page doit être positif.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("ERREUR - Numéro de page invalide.");
                }

            } else {
                // Vérification des commandes autorisées
                for (String command : authorizedCommands) {
                    if (input_user.equals(command)) {
                        is_input_ok = true;
                        break;
                    }
                }

                if (!is_input_ok) {
                    System.out.println("ERREUR - Commande invalide.");
                }
            }
        }

        return input_user;
    }

    /**
     * Fonction qui permet de demander une saisie à l'utilisateur : Les attendus pour oui ou non sont stockés dans les ensembles yes_answers et no_answers
     * prompt = Prompt qui demande à l'utilisateur de saisir
     */
    public static boolean input_yes_no(Scanner scanner, String prompt) {
        boolean is_input_ok = false;

        Set<String> yes_answers = new HashSet<>(Arrays.asList(
                "oui",
                "o",
                "yes",
                "y"
        ));
        Set<String> no_answers = new HashSet<>(Arrays.asList(
                "non",
                "n",
                "no"
        ));
        String input_user = "";
        //Tant que la saisie n'est pas conforme à ce qui est attendu, on redemande à l'utilisateur
        while (!is_input_ok) {
            System.out.println(prompt);
            input_user = scanner.nextLine();
            //On enlève les espaces
            input_user = input_user.trim();
            //On met en minuscules
            input_user = input_user.toLowerCase();
            if (input_user.trim().isEmpty()) {
                System.out.println("ERREUR - La saisie ne peut pas être à vide");
                is_input_ok = false;
            }else if ( (!yes_answers.contains(input_user.toLowerCase())) && (!no_answers.contains(input_user.toLowerCase())) ){
                System.out.println("ERREUR - Saisie incorrecte ! ");
                is_input_ok = false;
            }else {
                is_input_ok = true;
            }
        }
        //Si l'utilisateur a répondu oui, on renvoie vrai, sinon false
        if (yes_answers.contains(input_user.toLowerCase())) {
            return true;
        }else {
            return false;
        }
    }

}