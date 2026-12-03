package fr.fms.spring_salles.services;

import fr.fms.spring_salles.dao.ReservationRepository;
import fr.fms.spring_salles.entities.Reservation;
import fr.fms.spring_salles.entities.Salle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    /**
     * Constructeur du service avec injection des dépendances
     * @param reservationRepository
     */
    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }


    /**
     * Fonction qui retourne la liste des réservations d'une salle donnée
     * @param salle
     * @return List<Reservation>
     */
    public List<Reservation> getAllBySalle(Salle salle) {
        return reservationRepository.findAllBySalle(salle);
    }

    /**
     * Fonction qui retourne la liste des réservations pour une date donnée
     * @param date
     * @return List<Reservation>
     */
    public List<Reservation> getAllByDate(LocalDate date) {
        return reservationRepository.findAllByDate(date);
    }


    /**
     * Fonction pour savoir si une salle est libre ou non pour un créneau donné
     * @return
     */
    public boolean isSalleFree(Date date, LocalTime horaireDebut, LocalTime horaireFin){
        //TODO On doit vérifier si aucune réservation n'a lieu dans cet intervalle d'horaires, ce jour là




        return true;
    }

    /**
     * Fonction Ajout d'une réservation
     * @param date : Date de la réservation
     * @param horaireDebut : Heure de début de la réunion
     * @param horaireFin : Heure de fin de la réunion
     * @param salle : Salle réservée
     * @return
     */
    public Reservation addReservation(LocalDate date, LocalTime horaireDebut, LocalTime horaireFin, Salle salle) {
        Reservation reservation = new Reservation(date, horaireDebut, horaireFin, salle);
        reservationRepository.save(reservation);
        return reservation;
    }

    /**
     * Fonction pour la suppression d'une salle
     * @param id de la salle à supprimer
     */
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }


}
