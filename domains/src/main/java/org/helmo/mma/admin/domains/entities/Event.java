package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDateTime;
import java.time.LocalTime;

public record Event(IdRoom idRoom, Matricule matricule,
                    LocalDateTime start, LocalDateTime end,
                    String title, String summary) {

}
