package org.helmo.mma.admin.domains.service;


import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.Set;

/**
 * Interface représentant tout les salles, elle donne des méthode qui permet de récuper
 * des salles selon leur id
 */
public interface Rooms {

    /**
     * Retourne tout les clés du map pour pouvoir les parcourirs
     *
     * @return un iterator de {@link IdRoom} représent les clés de la map
     */
    Iterator<IdRoom> getKeys();

    /**
     * Retourn la salle lié au id
     *
     * @param id l'id de la salle
     * @return une salle
     */
    Room getRoom(IdRoom id);

    int getRoomsCount();

    void addToRoom(Set<Event> events);

    boolean isAvailable(LocalDateTime dateTime, IdRoom key);

}