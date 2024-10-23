package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDateTime;

/**
 * Record représentant une réservation. La reservation contient un idRoom, un matricule un date de début et de fin, un
 * déscription et un nombre de personne
 *
 * @param idRoom l'id de la salle
 * @param matricule le matricule de la personne
 * @param start le début
 * @param end la fin
 * @param summary la déscription
 * @param count le nombre de personne
 */
public record Reservation (IdRoom idRoom, Matricule matricule, LocalDateTime start, LocalDateTime end,
        String summary, int count ){

    /**
     * Crée une réservation à partir d'un tableau da donnée
     *
     * @param data un tableau de string contenant les infos d'une réservation
     */
    public Reservation(String... data) {
        this(
                new IdRoom(data[0]),
                new Matricule(data[1]),
                LocalDateTime.parse(data[2]),
                LocalDateTime.parse(data[3]),
                data[4],
                Integer.parseInt(data[5])
        );
    }
}
