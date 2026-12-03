package fr.fms.spring_salles.exceptions;

public class HourBeginAndEndException extends Exception{
    public HourBeginAndEndException(String msg) {
        super(msg);
    }
    public HourBeginAndEndException() {
            super("L'heure de début ne peut pas être après l'heure de fin.");
        }
}
