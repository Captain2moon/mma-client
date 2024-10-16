package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.util.Objects;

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
    private final IdRoom idRoom;
    private final String name;
    private final int capacity;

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
    }

    public IdRoom getIdRoom() {
        return idRoom;
    }

    public String getIdString() {
        return idRoom.getId();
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
