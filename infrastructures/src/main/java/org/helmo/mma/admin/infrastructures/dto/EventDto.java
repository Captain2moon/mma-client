package org.helmo.mma.admin.infrastructures.dto;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDateTime;

public record EventDto (String idroom, String matricule, LocalDateTime start, LocalDateTime end, String title,
                        String summary){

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
