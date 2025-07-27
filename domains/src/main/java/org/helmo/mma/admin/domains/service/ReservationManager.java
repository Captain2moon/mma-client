package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.DataBaseException;

import java.util.List;
import java.util.Map;

public interface ReservationManager {
    void importAndAddEventWithServices(List<Event> events, Map<Event, List<String>> servicesByEvent) throws DataBaseException;

    List<String> getServicesForReservation(String[] data) throws DataBaseException;
}
