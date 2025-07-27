package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * Interface représent un dépôt de réservation permettant de lire et d'enregistrer des événements,
 * ainsi que de récupérer leur identifiant unique à partir des informations de salle et d'horaire.
 * <p>
 *     Etend {@link CalendarRepository} pour intégrer les opération de base sur le calendrier
 * </p>
 */
public interface ReservationBD extends CalendarRepository{

    /**
     * Récupère l'identifiant d'une réservation à partir d'une salle, d'une date de dèbut et de fin
     *
     * @param idRoom l'identifiant de la salle
     * @param start la date et l'heure de début de la réservation
     * @param end la date et l'heure de fin de la réservation
     * @return l'identifiant de la réservation
     *
     * @throws ReadException si une erreur survient lors de la lecture des données
     */
    int getID(String idRoom, LocalDateTime start, LocalDateTime end) throws ReadException;

    /**
     * Récupère l'identifiant d'une réservation à partir d'une salle et d'une date de dèbut
     *
     * @param idRoom l'identifiant de la salle
     * @param start la date et l'heure de début de la réservation
     * @return l'identifiant de la réservation
     *
     * @throws ReadException si une erreur survient lors de la lecture des données
     */
    int getID(String idRoom, LocalDateTime start) throws ReadException;

    boolean overlaps(LocalDateTime start, LocalDateTime end) throws ReadException;

    @Override
    Set<Event> read() throws ReadException;

    @Override
    void addEvent(Event event, String username, String email) throws WriteFileException;
}
