package fr.fms.spring_salles.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

@Entity
public class Reservation {

    //private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private LocalDate date;
    private LocalTime horaireDebut;
    private LocalTime horaireFin;

    //plusieurs réservations peuvent être liées à la même salle
    @ManyToOne
    private Salle salle;

    //D'après ChatGPT ce constructeur vide sert à la création des tables par Hibernate
    public Reservation(){}

    public Reservation(LocalDate date, LocalTime horaireDebut, LocalTime horaireFin, Salle salle) {
        this.date = date;
        this.horaireDebut = horaireDebut;
        this.horaireFin = horaireFin;
        this.salle = salle;
    }

    public long getId() {
        return id;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getHoraireDebut() {
        return horaireDebut;
    }

    public void setHoraireDebut(LocalTime horaireDebut) {
        this.horaireDebut = horaireDebut;
    }

    public LocalTime getHoraireFin() {
        return horaireFin;
    }

    public void setHoraireFin(LocalTime horaireFin) {
        this.horaireFin = horaireFin;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", date=" + date +
                ", horaireDebut=" + horaireDebut +
                ", horaireFin=" + horaireFin +
                ", salle=" + salle +
                '}';
    }
}
