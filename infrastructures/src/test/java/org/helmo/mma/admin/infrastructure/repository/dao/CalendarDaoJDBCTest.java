package org.helmo.mma.admin.infrastructure.repository.dao;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.infrastructures.dao.CalendarDaoJDBC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.time.LocalDateTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CalendarDaoJDBCTest {
    private CalendarRepository calendarDao;

    @BeforeEach
    public void setUp() throws Exception {
        Connection connection = DriverManager.getConnection("jdbc:mysql://192.168.132.200:13306/Q230182", "Q230182", "0182");

        calendarDao = new CalendarDaoJDBC(connection);
    }

    @Test
    public void ShouldOneEvent_WhenCallRead() throws Exception {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2024, 11, 22, 10, 0),
                LocalDateTime.of(2024, 11, 22, 12, 30),
                "c'est un test",
                "c'est un test"
        );

        Set<Event> events = calendarDao.read();

        assertEquals(1, events.size());
        assertTrue(events.contains(event));
    }
}
