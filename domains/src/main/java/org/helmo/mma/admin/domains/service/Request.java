package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Reservation;

public interface Request {
    boolean canBook(Reservation reservation, Rooms rooms);
}
