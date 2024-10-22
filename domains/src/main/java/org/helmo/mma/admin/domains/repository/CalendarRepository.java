package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadFileException;

import java.util.Set;

/**
 * Interface qui gére la lecture et l'ecriture d'évenement, pour un calendrier
 *
 * @author Jason Engels
 * @version 1.0
 */
public interface CalendarRepository {
    /**
     * Lis les évenements d'un calendrier
     *
     * @return une collections d'évenement
     * @throws ReadFileException lancé s'il y a une erreur dans la lecture
     */
    Set<Event> readRepository() throws ReadFileException;

    void writeRepository();

    void addEvent(Event event, String username, String email);
}
