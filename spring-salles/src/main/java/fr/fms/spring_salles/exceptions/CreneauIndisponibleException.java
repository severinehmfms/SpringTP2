package fr.fms.spring_salles.exceptions;

public class CreneauIndisponibleException extends Exception{
    public CreneauIndisponibleException(String msg) {
        super(msg);
    }
    public CreneauIndisponibleException() {
        super("Salle déjà réservée pour ce créneau.");
    }
}

