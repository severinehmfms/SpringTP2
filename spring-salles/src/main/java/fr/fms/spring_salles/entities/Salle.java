package fr.fms.spring_salles.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Collection;

@Entity
public class Salle implements Serializable {
    //private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private int capacity;

    //Une salle est liée à plusieurs réservations
    @OneToMany(mappedBy = "salle")
    private Collection<Reservation> reservations;

    //D'après ChatGPT ce constructeur vide sert à la création des tables par Hibernate
    public Salle(){}

    /**
     * Constructeur avec nom et capacité de la salle
     * @param name
     * @param capacity
     */
    public Salle(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Collection<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(Collection<Reservation> reservations) {
        this.reservations = reservations;
    }

    @Override
    public String toString() {
        return "Salle{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", capacity=" + capacity +
                ", reservations=" + reservations +
                '}';
    }
}
