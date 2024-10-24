package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Reservation;
import org.helmo.mma.admin.domains.repository.CalendarRepository;

/**
 * Interface qui gére les requête de reservation
 */
public interface Request {
    /**
     * Vérifie si on peux reserver. si la salle est assez grand et libre
     *
     * @param reservation la réservation à vérifie
     * @param rooms la piece de la réservation
     * @return true si on peux reserver. Salle libre et assez grand
     */
    boolean canBook(Reservation reservation, Rooms rooms);

    String encodeReservation(String[] dataReservation, Rooms allRoom, Users allUser, CalendarRepository calendarRepository);
}
