package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDateTime;
import java.util.Set;

public interface ReservationBD extends CalendarRepository{
    int getID(String idRoom, LocalDateTime start, LocalDateTime end) throws ReadException;

    int getID(String idRoom, LocalDateTime start) throws ReadException;

    @Override
    Set<Event> read() throws ReadException;

    @Override
    void addEvent(Event event, String username, String email) throws WriteFileException;
}
