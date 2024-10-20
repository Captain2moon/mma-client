package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDateTime;

public record Event(IdRoom idRoom, Matricule matricule,
                    LocalDateTime start, LocalDateTime end,
                    String description, String title) {
}
