package fr.fms.spring_salles.services;

import fr.fms.spring_salles.dao.SalleRepository;
import fr.fms.spring_salles.entities.Salle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SalleService {

    private final SalleRepository salleRepository;

    /**
     * Constructeur du service avec injection des dépendances
     * @param salleRepository
     */
    public SalleService(SalleRepository salleRepository) {
        this.salleRepository = salleRepository;
    }

    /**
     * Fonction qui renvoie l'objet Salle correspondant à l'id
     * @param id
     * @return
     */
    public Salle getSalleById(long id){
        return salleRepository.findById(id);
    }

    /**
     * Fonction qui retourne la liste des salles
     * @return
     */
    public List<Salle> getAllSalles() {
        return salleRepository.findAllByOrderByIdAsc();
    }

    /**
     * Fonction qui retourne la liste des salles dont la capacité est supérieure à la capacité entrée en paramètre
     * @return
     */
    public List<Salle> getSallesByCapacityGreatherThan(int capacity) {
        return salleRepository.findByCapacityGreaterThanEqual(capacity);
    }

    /**
     * Fonction qui va retourner la liste des id des salles (pour les contrôles)
     * @return List<Long>
     */
    public List<Long> getSallesIdList(List<Salle> listSalles){
        //List<Salle> listSalles = getAllSalles();
        List<Long> authorized_ids = new ArrayList<>();
        //On récupère la liste des id autorisés pour la salle
        for (Salle s : listSalles) {
            authorized_ids.add(s.getId());
        }
        return authorized_ids;
    }

    /**
     * Retourne la liste des salles disponibles pour un créneau
     * @param date
     * @param horaireDebut
     * @param horaireFin
     * @return
     */
    public List<Salle> getSallesDisponibles(LocalDate date, LocalTime horaireDebut, LocalTime horaireFin){
        return salleRepository.findSallesDisponibles(
                date, horaireDebut, horaireFin
        );
    }

    /**
     * Retourne la liste des salles libres pour une date
     * @param date
     * @return
     */
    /*public List<Salle> getSallesLibresByDate(LocalDate date) {
        return salleRepository.findSallesLibresByDate(date);
    }*/

    /**
     * Retourne la liste des salles libres pour une date, un créneau ET une capacité
     * @param date
     * @return
     */
    /*public List<Salle> getSallesLibresByDateAndCapacity(LocalDate date, int capacity) {
        return salleRepository.findSallesLibresByDateAndCapacity(date, capacity);
    }*/
    public List<Salle> getSallesDisponiblesAndCapacity(LocalDate date, LocalTime horaireDebut, LocalTime horaireFin, int capacity) {
        return salleRepository.findSallesLibresByDateAndCapacity(date, horaireDebut, horaireFin, capacity);
    }

    /**
     * Fonction Ajout d'une salle
     * @param name : Nom de la salle
     * @param capacity : Capacité de la salle
     * @return
     */
    public Salle addSalle(String name, int capacity) {
        Salle salle = new Salle(name, capacity);
        salleRepository.save(salle);
        return salle;
    }

    /**
     * Fonction Modification d'une salle
     * @param id de la salle à modifier
     * @param name : nouveau valeur pour le nom
     * @param capacity : nouvelle valeur pour la capacité
     * @return
     */
    public Salle updateSalle(long id, String name, int capacity) {
        Salle salle = salleRepository.findById(id);
        if (salle != null){
            salle.setName(name);
            salle.setCapacity(capacity);
            salleRepository.save(salle);
        }else{
            new RuntimeException("Salle introuvable");
        }
        return salle;
    }

    /**
     * Fonction pour la suppression d'une salle
     * @param id de la salle à supprimer
     */
    public void deleteSalle(Long id) {
        salleRepository.deleteById(id);
    }

}
