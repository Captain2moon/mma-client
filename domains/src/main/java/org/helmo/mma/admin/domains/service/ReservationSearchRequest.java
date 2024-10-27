package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class ReservationSearchRequest {
    private Rooms allRoom;

    public ReservationSearchRequest(Rooms allRoom) {
        this.allRoom = allRoom;
    }

    public List<String> searchPotentialReservation(String[] dataSearch) {
        List<String> potentialReservation = new ArrayList<>();
        LocalDate date = LocalDate.parse(dataSearch[0]);
        int users = Integer.parseInt(dataSearch[1]);
        int duration = Integer.parseInt(dataSearch[2]);

        return potentialReservation;
    }

    private void triByPoint(LocalDate dateDesirer, int users, int duration) {
        int point = 0;
        LocalDate datePropose = dateDesirer;
        Set<Room> rooms = new HashSet<>();

        getRoomsByCapacity(users, rooms);

        for (Room room : rooms) {
            long daysDiff = ChronoUnit.DAYS.between(datePropose, dateDesirer);
            point += (int) (100 / daysDiff + 1);


        }
    }

    private void getRoomsByCapacity(int users, Set<Room> rooms) {
        for (Iterator<IdRoom> it = allRoom.getKeys(); it.hasNext(); ) {
            IdRoom key = it.next();
            if (allRoom.getRoom(key).getCapacity() >= users) {
                rooms.add(allRoom.getRoom(key));
            }
        }
    }
}
