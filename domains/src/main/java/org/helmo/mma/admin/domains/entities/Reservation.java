package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public record Reservation (IdRoom idRoom, Matricule matricule, LocalDateTime start, LocalDateTime end,
        String summary, int count ){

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
