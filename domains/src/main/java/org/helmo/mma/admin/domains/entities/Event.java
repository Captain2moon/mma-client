package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDateTime;

/**
 * Record représent un évent. Un évent posséde un id de salle, un matricule uilisateir, et date de début et de fin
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
     * @param reservation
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

}
