package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDateTime;

public record Event(IdRoom idRoom, Matricule matricule,
                    LocalDateTime start, LocalDateTime end,
                    String title, String summary) {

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

    public String getUid(String date) {
        return String.format("%s-%s-%s", idRoom().getId(), date , matricule().getUserMatricule());
    }

}
