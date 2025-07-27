package org.helmo.mma.admin.domains.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.repository.SqlDataStorage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ReservationService implements ReservationManager {
    private final SqlDataStorage storage;
    private static final Logger LOGGER = LogManager.getLogger();

    public ReservationService(SqlDataStorage storage) {
        this.storage = storage;
    }

    public void addReservation(Event event, List<Integer> services) throws DataBaseException{
        try {
            storage.beginTransaction();

            storage.getCalendarRepository().addEvent(event, null, null);
            int idReservation = storage.getCalendarRepository().getID(event.idRoom().getId(), event.start(), event.end());

            for (var id_service : services) {
                if (!storage.getServiceRepository().isIdExist(id_service)) {
                    throw new IllegalArgumentException("'id_service' " + id_service + " n'existe pas !");
                }
                storage.getReservationServiceRepository().addReservationService(idReservation, id_service);
            }

            storage.commitTransaction();
        } catch (DataBaseException | WriteFileException | ReadException | IllegalArgumentException e) {
            storage.rollbackTransaction();
            LOGGER.error("Erreur lors de la transaction", e);
            throw new DataBaseException("La transaction à échoué: \n" + e.getMessage());
        }
    }

    @Override
    public void importAndAddEventWithServices(List<Event> events, Map<Event, List<String>> servicesByEvent) throws DataBaseException{
        try {
            storage.beginTransaction();

            for (var event : events) {
                List<String> services = servicesByEvent.get(event);
                validateEventCreationConstraints(event, services);
            }

            for (var event : events) {
                List<String> services = servicesByEvent.get(event);
                linkEventToServices(event, services);
            }

            storage.commitTransaction();
        }  catch (ReadException | DataBaseException | WriteFileException e) {
            storage.rollbackTransaction();
            LOGGER.error("Erreur lors de la transaction", e);
            throw new DataBaseException("\n" + e.getMessage());
        }
    }

    private void linkEventToServices(Event event, List<String> services) throws ReadException, WriteFileException {
        storage.getCalendarRepository().addEvent(event, null, null);
        int idEvent = storage.getCalendarRepository().getID(event.idRoom().getId(), event.start(), event.end());

        for (var service : services) {
            int idService = storage.getServiceRepository().getId(service);

            if (idService == -1) {
                throw new ReadException("Le service n'existe pas !");
            }

            storage.getReservationServiceRepository().addReservationService(idEvent, idService);
        }
    }

    private void validateEventCreationConstraints(Event event, List<String> services) throws DataBaseException, ReadException {
        assertFalse(storage.getRoomRepository().existsRoom(event.idRoom()), "La salle n'existe pas !");
        assertFalse(storage.getUserRepository().existsUser(event.matricule()), "L'utilisateur n'existe pas !");
        for (String service : services) {
            assertFalse(storage.getServiceRepository().existLabel(service), "Le service n'existe pas !");
        }
        assertTrue(storage.getCalendarRepository().overlaps(event.start(), event.end()), "Superposition des réservations");
    }

    @Override
    public List<String> getServicesForReservation(String[] data) throws DataBaseException {
        List<String> services = new ArrayList<>();

        try {
            String idRoom = data[1];
            LocalDateTime start = LocalDateTime.of(LocalDate.parse(data[0]), LocalTime.parse(data[2]));

            int idReservation = storage.getCalendarRepository().getID(idRoom, start);
            List<Integer> idService = storage.getReservationServiceRepository().getServices(idReservation);
            for (var id_service : idService) {
                services.add(storage.getServiceRepository().getLabel(id_service));
            }

        } catch (ReadException e) {
            LOGGER.error(e.getMessage());
            throw new DataBaseException("La transaction à échoué: \n" + e.getMessage());
        }

        return services;
    }

    private static void assertFalse(boolean condition, String message) throws DataBaseException {
        if (!condition) {
            throw new DataBaseException(message);
        }
    }

    private static void assertTrue(boolean condition, String message) throws DataBaseException {
        if (condition) {
            throw new DataBaseException(message);
        }
    }
}
