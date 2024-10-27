package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Room;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Record qui gére les Proposition de room
 *
 * @param room la salle proposé
 * @param date la date proposé
 * @param startTime la premier heure libre de la salle
 * @param endTime la dernier heure libre de la salle
 * @param diffCapacity la différence entre la capacity proposé et la capacité de la salle
 */
public record RoomProposal (Room room, LocalDate date, LocalTime startTime, LocalTime endTime, int diffCapacity){

    /**
     * Retourne un tableau de donnée à affiché (la idrRoom, la date, l'heure de débus et de fin)
     *
     * @return un tableau de donnée à afficher
     */
    public String[] toStringTab() {
        return new String[] {
                room.getIdString(),
                date.toString(),
                startTime.toString(),
                endTime.toString(),
        };
    }

    /**
     * Retourne la différence entre début et fin
     *
     * @return la différence entre les deux heure de débus et de fin
     */
    public int getDuration() {
        return endTime.getHour() - startTime.getHour();
    }
}
