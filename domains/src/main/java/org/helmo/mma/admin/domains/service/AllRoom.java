package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
    public void addEventToRoom(Event event, IdRoom key) {
        Objects.requireNonNull(event);

        getRoom(key).add(event);
    }

    @Override
    public boolean isKey (String idRoom) {
        return rooms.containsKey(new IdRoom(idRoom));
    }

    @Override
    public boolean isAvailable(LocalDateTime dateTime, IdRoom key) {
        return getRoom(key).isAvailable(dateTime);
    }

    @Override
    public void initEventToRoom(Set<Event> events) {
        events.forEach(event -> getRoom(event.idRoom()).add(event));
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

    @Override
    public boolean canOccupy(int capacity, IdRoom room) {
        return getRoom(room).canOccupy(capacity);
    }

    @Override
    public String[][] initSlotsCalendar(List<LocalTime> slots,List<String> keys, LocalDate date) {
        String[][] slotOccupied = new String[getRoomsCount()][slots.size()];

        int salle = 0;
        for (Iterator<IdRoom> it = getKeys(); it.hasNext(); ) {
            IdRoom key = it.next();
            keys.add(key.getId());

            int slot = 0;
            for (LocalTime time : slots) {
                slotOccupied[salle][slot] = String.format("| %s ", isAvailable(LocalDateTime.of(date, time), key) ? "   " : " X ");
                ++slot;
            }
            ++salle;
        }

        return slotOccupied;
    }

    @Override
    public String getEvent(String[] data, Users allUser, List<String> services) {
        Room room = getRoom(new IdRoom(data[1]));

        return room.getEvent(data, allUser, services);
    }

    @Override
    public List<Event> getAllEventsInPeriod(IdRoom id, LocalDate start, LocalDate end) {
        Room room = getRoom(id);
        return room.getAllEventsInPeriod(start, end);
    }

}