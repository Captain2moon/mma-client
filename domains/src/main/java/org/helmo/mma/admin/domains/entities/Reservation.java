package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDateTime;

public record Reservation (IdRoom idroom, Matricule matricule, LocalDateTime start,
                           LocalDateTime end, String summary, int countUser){

}
