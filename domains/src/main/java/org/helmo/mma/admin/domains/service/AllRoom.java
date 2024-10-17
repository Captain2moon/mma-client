package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Classe qui gérer tout les salles du systéme. Il contient un map avec comme clé l'id
 * et commme valeur la salle lié au id.
 *
 * @author Jason Engels
 * @version 1.0
 */
public class AllRoom implements Rooms {
    private final Map<IdRoom, Room> rooms;

    /**
     * Crée un Objet AllUser qui stock tout les utilisateurs du systéme
     *
     * @param setRooms Un set d'utilisateur
     */
    public AllRoom(Set<Room> setRooms) {
        Objects.requireNonNull(setRooms);

        rooms = setRooms.stream()
                .collect(Collectors.toMap(
                        Room::getIdRoom,
                        room -> room
                ));
    }

    @Override
    public int getRoomsCount() {
        return rooms.size();
    }

    @Override
    public Iterator<IdRoom> getKeys() {
        return rooms.keySet().iterator();
    }

    @Override
    public Room getRoom(IdRoom id) {
        return rooms.get(id);
    }
}
