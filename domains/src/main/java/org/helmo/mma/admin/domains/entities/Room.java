package org.helmo.mma.admin.domains.entities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Représent une salle dans le systéme
 * <p>
 *     Cette classe contient des informations essentielles concernant un utilisateur
 *     notament son id, son nom et sa capacité
 * </p>
 *
 * @version 1.0
 * @author Jason Engels
 */
public class Room {
    private static final Logger LOGGER = LogManager.getLogger();

    private final IdRoom idRoom;
    private final String name;
    private final int capacity;
    private final Set<Event> events;

    /**
     * Crée une salle à partir de son id, nom et capacité
     *
     * @param idRoom l'id de la salle en form XX0 (X = un lettre majuscule, 0 un chiffre)
     * @param name le nom de la salle
     * @param capacity le nombre de personne que la salle peux contenir
     */
    public Room(IdRoom idRoom, String name, int capacity) {
        this.idRoom = Objects.requireNonNull(idRoom);
        this.name = Objects.requireNonNull(name);
        this.capacity = capacity;
        this.events = new HashSet<>();
    }

    public IdRoom getIdRoom() {
        return idRoom;
    }

    /**
     * Retourne l'id de la salle en format string
     *
     * @return un string représentant l'id de la salle
     */
    public String getIdString() {
        return idRoom.getId();
    }

    /**
     * Ajout un évenement à la salle
     *
     * @param event l'évenement à ajouter
     */
    public void add(Event event) {
        events.add(Objects.requireNonNull(event));
    }

    /**
     * Vérifie que la salle est libre à la date et l'heure indiquer. Si la date et l'heure ne se trouve pas entre
     * la la date et heure de début et de fin (ou égal à une des deux) retourne true
     *
     * @param dateTime l'heure à la quelle la salle est vérifier
     * @return true si la salle est libre à la date et heure indiquer
     */
    public boolean isAvailable(LocalDateTime dateTime) {
        for (Event event : events) {
            if (isBetween(dateTime, event)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Vérifie si la salle est assez grand pour être occuper par le nombre de personne
     *
     * @param capacity la capacité que on veux occuper
     * @return true si la salle est assez grand
     */
    public boolean canOccupy (int capacity) {
        return capacity <= this.capacity;
    }

    private boolean isBetween(LocalDateTime dateTime, Event event) {
        return (dateTime.equals(event.start()) || dateTime.equals(event.end())
        || (dateTime.isAfter(event.start()) && dateTime.isBefore(event.end()))
        );
    }

    @Override
    public boolean equals(Object other) {
        return this == other || other instanceof Room that && idRoom.equals(that.idRoom);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idRoom);
    }

    @Override
    public String toString() {

        return String.format("Room(IdRoom: %s, Name: %s, Capacity: %d)",
                idRoom.getId(), name, capacity);
    }
}
