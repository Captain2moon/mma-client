package org.helmo.mma.admin.infrastructure.repository.dao;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.domains.repository.ReservationBD;
import org.helmo.mma.admin.domains.repository.SqlDataStorage;
import org.helmo.mma.admin.domains.service.ReservationService;
import org.helmo.mma.admin.infrastructures.dao.CalendarDaoJDBC;
import org.helmo.mma.admin.infrastructures.storage.SqlDataStorageJDBC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.time.LocalDateTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CalendarDaoJDBCTest {
    private ReservationBD calendarDao;
    private Connection connection;

    @BeforeEach
    public void setUp() throws Exception {
        this.connection = DriverManager.getConnection("jdbc:sqlite:src\\test\\resources\\dbTest.sqlite");

        calendarDao = new CalendarDaoJDBC(connection);
    }

    @Test
    public void ShouldOneEvent_WhenCallRead() throws Exception {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "c'est un test",
                "c'est un test"
        );
        SqlDataStorage dataStorage = new SqlDataStorageJDBC(connection);
        dataStorage.beginTransaction();
        dataStorage.getCalendarRepository().addEvent(event, null, null);

        Set<Event> events = calendarDao.read();

        assertTrue(events.contains(event));
        dataStorage.rollbackTransaction();
    }

    @Test
    public void ShouldId1_WhenCallgetId() throws Exception {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "c'est un test",
                "c'est un test"
        );
        SqlDataStorage dataStorage = new SqlDataStorageJDBC(connection);
        dataStorage.beginTransaction();
        dataStorage.getCalendarRepository().addEvent(event, null, null);

        var id = calendarDao.getID("LC1",
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30));

        assertEquals(1, id);
        dataStorage.rollbackTransaction();
    }

    @Test
    public void ShouldId1_WhenCallgetIdWithoutEndDate() throws Exception {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "c'est un test",
                "c'est un test"
        );
        SqlDataStorage dataStorage = new SqlDataStorageJDBC(connection);
        dataStorage.beginTransaction();
        dataStorage.getCalendarRepository().addEvent(event, null, null);

        var id = calendarDao.getID("LC1",
                LocalDateTime.of(2048, 11, 22, 10, 0));

        assertEquals(1, id);
        dataStorage.rollbackTransaction();
    }

    @Test
    public void ShouldMinusOne_WhenCallgetIdWithNoReservation() throws Exception {
        var id = calendarDao.getID("LC1",
                LocalDateTime.of(2048, 11, 22, 10, 0));

        assertEquals(-1, id);
    }

    @Test
    public void ShouldMinusOne_WhenCallgetIdWithNoReservation2() throws Exception {
        var id = calendarDao.getID("LC1",
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30));

        assertEquals(-1, id);
    }
}
