package fr.fms.spring_salles.entities;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Reservation {

    //private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private Date date;
    //Voir pour horaire début et fin

    //plusieurs réservations peuvent être liées à la même salle
    @ManyToOne
    private Salle salle;

    //D'après ChatGPT ce constructeur vide sert à la création des tables par Hibernate
    public Reservation(){}

    public long getId() {
        return id;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", date=" + date +
                ", salle=" + salle +
                '}';
    }
}
