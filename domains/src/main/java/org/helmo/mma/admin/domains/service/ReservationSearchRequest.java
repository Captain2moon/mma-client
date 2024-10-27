package org.helmo.mma.admin.domains.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

/**
 * Classe qui gére les requete de réservation
 */
public class ReservationSearchRequest implements RequestSearch {
    private final Rooms allRoom;

    /**
     * Inisialiser la classe
     *
     * @param allRoom l'ensemble des salles du systéme
     */
    public ReservationSearchRequest(Rooms allRoom) {
        this.allRoom = allRoom;
    }

    @Override
    public List<String[]> findAvailableRooms(String[] dataSearch) {
        List<RoomProposal> proposals = new ArrayList<>();
        LocalDate date = LocalDate.parse(dataSearch[0]);
        int duration = Integer.parseInt(dataSearch[2]);
        int capacity = Integer.parseInt(dataSearch[1]);


        getReservationByPoint(date, capacity, duration, proposals);

        proposals.sort(Comparator.comparing(RoomProposal::date)
                .thenComparing(RoomProposal::getDuration)
                .thenComparing(RoomProposal::diffCapacity));


        List<RoomProposal> topProposal = proposals.stream()
                .distinct()
                .limit(5)
                .toList();

        List<String[]> result = new ArrayList<>();

        for (RoomProposal proposal : topProposal) {
            result.add(proposal.toStringTab());
        }

        return result;
    }

    private void getReservationByPoint(LocalDate date, int capacity, int duration, List<RoomProposal> reservations) {
        for (int i = 0; i <= 3; ++i ) {
            LocalDate dateToSearch = date.plusDays(i);

            for (Iterator<IdRoom> it = allRoom.getKeys(); it.hasNext(); ) {
                IdRoom key = it.next();

                Room room = allRoom.getRoom(key);

                if (room.canOccupy(capacity)) {
                    List<LocalTime[]> availableTimes = room.getPeriode(duration, dateToSearch);

                    for (LocalTime[] times : availableTimes) {
                        LocalTime startTime = times[0];
                        LocalTime endTime = times[1];

                        int diffCapacity = room.getCapacity() - capacity;
                        reservations.add(new RoomProposal(room, dateToSearch, startTime, endTime, diffCapacity));
                    }
                }
            }
        }
    }
}
