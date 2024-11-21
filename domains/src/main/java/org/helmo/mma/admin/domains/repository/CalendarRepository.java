package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;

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
     * @throws ReadException lancé s'il y a une erreur dans la lecture
     */
    Set<Event> read() throws ReadException;

    /**
     * Ajoute un évenement dans le repository
     *
     * @param event l'évenement à ajouter
     * @param username le nom du l'utilisateur
     * @param email le mail de l'utilisateur
     */
    void addEvent(Event event, String username, String email) throws WriteFileException;
}
