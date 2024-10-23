package org.helmo.mma.admin.infrastructures.dto;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDateTime;

/**
 * Data transfert objet de {@link Event} stocke provisoirement les donnée des event
 *
 * @param idroom l'id de la salle
 * @param matricule le matricule de l'utilisateur
 * @param start l'heure de début
 * @param end l'heure de fin
 * @param title le titre
 * @param summary la déscription
 */
public record EventDto (String idroom, String matricule, LocalDateTime start, LocalDateTime end, String title,
                        String summary){

    /**
     * Crée un évenement à partir des donnée du dto
     *
     * @return l'évenement
     */
    public Event createEvent() {
        return new Event(
                new IdRoom(idroom),
                new Matricule(matricule),
                start,
                end,
                title,
                summary
        );
    }
}
