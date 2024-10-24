package org.helmo.mma.admin.domains.service;


import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * Interface représentant tout les salles, elle donne des méthode qui permet de récuper
 * des salles selon leur id
 */
public interface Rooms {

    /**
     * Retourne tout les clés du map pour pouvoir les parcourirs
     *
     * @return un iterator de {@link IdRoom} représent les clés de la map
     */
    Iterator<IdRoom> getKeys();

    /**
     * Retourn la salle lié au id
     *
     * @param id l'id de la salle
     * @return une salle
     */
    Room getRoom(IdRoom id);

    /**
     * retourne le nombre de room
     *
     * @return le nombre de room
     */
    int getRoomsCount();

    /**
     * Ajoute un évenements à une salle
     *
     * @param events l'évenement à ajouter
     */
    void initEventToRoom(Set<Event> events);

    /**
     * Ajoute un évenement à la salle
     *
     * @param event l'evenement à ajouter
     * @param key l'id de la salle
     */
    void addEventToRoom(Event event, IdRoom key);

    /**
     * Vérifie que la salle est libre à l'heure indiquer
     *
     * @param dateTime l'heure à vérifier
     * @param key l'id de la salle
     * @return true si la salle est libre à l'heure indiquer
     */
    boolean isAvailable(LocalDateTime dateTime, IdRoom key);

    /**
     * Vérifie si l'id existe
     *
     * @param idRoom id de la salle
     * @return true si l'id existe
     */
    boolean isKey (String idRoom);

    boolean canOccupy(int capacity, IdRoom room);

    String[][] initSlotsCalendar(List<LocalTime> slots,List<String> keys, LocalDate date);

}