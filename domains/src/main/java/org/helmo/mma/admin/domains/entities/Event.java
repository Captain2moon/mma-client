package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDateTime;

/**
 * Record représent un évent. Un évent posséde un id de salle, un matricule utilisateur, une date de début et de fin ,
 * un titre et un déscription
 *
 * @param idRoom l'id de la salle
 * @param matricule le matricule de l'utilisateur
 * @param start l'heure et date de début
 * @param end l'heure et date de fin
 * @param title le titre de l'event
 * @param summary la déscription de l'évent
 */
public record Event(IdRoom idRoom, Matricule matricule,
                    LocalDateTime start, LocalDateTime end,
                    String title, String summary) {

    /**
     * Crée un évent à partir d'un réservation
     *
     * @param reservation la réservation à encodé
     */
    public Event(Reservation reservation) {
        this(
                reservation.idRoom(),
                reservation.matricule(),
                reservation.start(),
                reservation.end(),
                reservation.summary(),
                reservation.summary()
        );
    }

    /**
     * Vérifie si la date et heure se trouve entre la date heure de début et de fin ou égale à un des deux
     *
     * @param dateTime la date heure à vérifier
     * @return true si la date est compris entre start et end ou égal à une des deux
     */
    public boolean isBetween(LocalDateTime dateTime) {
        return (dateTime.equals(start()))
                || (dateTime.isAfter(start()) && dateTime.isBefore(end())
        );
    }



    /**
     * Vérifie si la date et heure se trouve entre la date heure de début et de fin ou égale à un l'heure de départ
     * mais plus petit que l'heure de fin
     *
     * @param dateTime la date heure à vérifier
     * @return true si la date est compris entre start et end ou égal à l'heure de départ
     */
    public boolean isBetweenButNotEnd(LocalDateTime dateTime) {
        return (dateTime.equals(start()) || (dateTime.isAfter(start()) && dateTime.isBefore(end())));
    }

    public boolean overlaps(Event other) {
        return this.start().isBefore(other.end()) && other.start().isBefore(this.end());
    }
}
