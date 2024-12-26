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
import java.util.Arrays;
import java.util.List;

public class ReservationService {
    private final SqlDataStorage storage;
    private static final Logger LOGGER = LogManager.getLogger();

    public ReservationService(SqlDataStorage storage) {
        this.storage = storage;
    }

    public void addReservation(Event event, List<Integer> services) throws DataBaseException{
        try {
            storage.beginTransaction();

            storage.getCalendarRepository().addEvent(event, null, null); // todo: Modifier cette méthode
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
            LOGGER.error(e.getMessage());
            throw new DataBaseException("La transaction à échoué: \n" + e.getMessage());
        }
    }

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
}
