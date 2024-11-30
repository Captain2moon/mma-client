package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Reservation;
import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.domains.repository.SqlDataStorage;

/**
 * Interface qui gére les requête de reservation
 */
public interface Request {
    /**
     * Encode une donnée à partir de donnée fournit par l'utilisateur. Et si on peux l'enregistre, il l'ajout au room
     * correspondant et au dépot calendrier
     *
     * @param dataReservation le donnée de réservation (idRoom, matricule, date de début et de fin, la déscribtion,
     *                        le nombre de personne
     * @param allRoom l'ensemble de piece
     * @param allUser l'ensemble de utilisateur
     * @param calendarRepository le dépos du calendrier
     * @return un String étant les message afficher si l'encodage est correct
     */
    String encodeReservation(String[] dataReservation, Rooms allRoom, Users allUser,
                                    CalendarRepository calendarRepository, SqlDataStorage dataStorage) throws WriteFileException, DataBaseException;
}
