package org.helmo.mma.admin.infrastructure.repository.dao;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.ReservationServiceRepository;
import org.helmo.mma.admin.infrastructures.dao.ReservationServiceDaoJDBC;
import org.helmo.mma.admin.infrastructures.storage.SqlDataStorageJDBC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservationServiceDaoJDBCTest {
    private ReservationServiceRepository reservationService;
    private Connection connection;

    @BeforeEach
    public void setUp() throws Exception {
        this.connection = DriverManager.getConnection("jdbc:sqlite:src\\test\\resources\\dbTest.sqlite");

        this.reservationService = new ReservationServiceDaoJDBC(connection);
    }

    @Test
    public void ShouldAddOneReservation_WhenidReservationAndidServiceIsCorrect() throws Exception {
        int id_Reservation = 1;
        int id_Service = 2;
        var storage = new SqlDataStorageJDBC(connection);

        storage.beginTransaction();

        var result = storage.getReservationServiceRepository().addReservationService(id_Reservation, id_Service);

        assertEquals(1, result);

        storage.rollbackTransaction();
    }

    @Test
    public void ShouldAllServicesForOneReservation_WhenReservationExist() throws Exception {
        var storage = new SqlDataStorageJDBC(connection);
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "c'est un test",
                "c'est un test"
        );
        var id_Service = 1;

        storage.beginTransaction();

        storage.getCalendarRepository().addEvent(event, null, null);
        var id_Reservation = storage.getCalendarRepository().getID(
                "LC1",
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30));

        storage.getReservationServiceRepository().addReservationService(id_Reservation, id_Service);

        var id = storage.getReservationServiceRepository().getServices(id_Reservation);

        for (var service : id) {
            assertEquals(id_Service, service);
        }

        storage.rollbackTransaction();
    }

}
