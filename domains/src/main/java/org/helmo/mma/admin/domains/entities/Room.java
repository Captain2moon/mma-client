package org.helmo.mma.admin.domains.entities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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

    public String getIdString() {
        return idRoom.getId();
    }

    public void add(Event event) {
        events.add(Objects.requireNonNull(event));
    }

    public boolean isAvailable(LocalDateTime dateTime) {
        for (Event event : events) {
            if (isBetween(dateTime, event)) {
                return false;
            }
        }

        return true;
    }

    private static boolean isBetween(LocalDateTime dateTime, Event event) {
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
