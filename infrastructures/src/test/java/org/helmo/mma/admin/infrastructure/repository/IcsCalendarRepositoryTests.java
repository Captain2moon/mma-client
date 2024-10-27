package org.helmo.mma.admin.infrastructure.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.CreateFileException;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.infrastructures.repository.IcsCalendarRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class IcsCalendarRepositoryTests {
    Path path;
    private IcsCalendarRepository calandarRepository;

    @BeforeEach
    public void setUp() throws Exception {
        this.path = Paths.get("src/test/resources/calandar.ics");

        this.calandarRepository = new IcsCalendarRepository(path);
    }

    @Test
    void givenCorrectPath_whenCallReadEvent_thenAddEventInFile() throws Exception {
        initEvent();
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("P070039"),
                LocalDateTime.of(2024, 9, 15, 9, 0),
                LocalDateTime.of(2024, 9, 15, 10, 0),
                "Présentation des nouveaux, de l'UE, des modalités.",
                "Réunion kickoff pour l'AI"
                );

        Set<Event> events = calandarRepository.readRepository();

        assertEquals(1, events.size());
        assertTrue(events.contains(event));
    }

    @Test
    void givenFileExist_whenCallReadRepository_ThenInitCalendar() throws Exception {
        IcsCalendarRepository newCalandarRepository = new IcsCalendarRepository(path);
        initEvent();

        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("P070039"),
                LocalDateTime.of(2024, 9, 15, 9, 0),
                LocalDateTime.of(2024, 9, 15, 10, 0),
                "Présentation des nouveaux, de l'UE, des modalités.",
                "Réunion kickoff pour l'AI"
        );

        Set<Event> events = newCalandarRepository.readRepository();

        assertEquals(1, events.size());
        assertTrue(events.contains(event));
    }

    @Test
    void givenCorrectEvent_whenAddEvent_thenAddEventInFile() throws Exception {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("P070039"),
                LocalDateTime.of(2024, 9, 15, 9, 0),
                LocalDateTime.of(2024, 9, 15, 10, 0),
                "Présentation des nouveaux, de l'UE, des modalités.",
                "Présentation des nouveaux, de l'UE, des modalités."
        );

        calandarRepository.addEvent(event, "Jason Engels", "j.engels@helmo.be");
        Set<Event> events = calandarRepository.readRepository();

        assertEquals(1, events.size());
        for (Event e : events) {
            assertEquals(event, e);
        }
    }

    @Test
    void giventIncorrectPath_whenCallConstruct_thenReturnIOException() {
        Path invalidPath = Paths.get("/invalid/path/calandar.ics");

        assertThrows(CreateFileException.class, () -> {
            new IcsCalendarRepository(invalidPath);
        });
    }

    @Test
    void givenIncorrectDataInFile_whenCallConstruct_thenReturnParseException() throws IOException, CreateFileException, ReadFileException {
        Files.write(path, "Invalid ICS data".getBytes());

        assertThrows(ReadFileException.class, calandarRepository::readRepository);
    }

    @Test
    void givenIncorrectDataInExistFile_whenCallConstruct_thenReturnParseException() throws IOException, CreateFileException, ReadFileException {
        Files.write(path, "Invalid ICS data".getBytes());

        assertThrows(ReadFileException.class, () -> {
            new IcsCalendarRepository(path);
        });
    }

    private void initEvent() throws Exception {
        Files.write(path,
                """
                BEGIN:VCALENDAR
                VERSION:2.0
                PRODID:-//Example Corp//Calendar App//EN
                BEGIN:VEVENT
                DTSTAMP:20240912T122300Z
                UID:lc1-20240912T122300Z-P070039
                ORGANIZED;CN=Jason Engels:MAILTO:j.engels@helmo.be
                DTSTART:20240915T090000Z
                DTEND:20240915T100000Z
                SUMMARY: Réunion kickoff pour l'AI
                DESCRIPTION:Présentation des nouveaux, de l'UE, des modalités.
                LOCATION:LC1
                END:VEVENT
                END:VCALENDAR
                """.getBytes());
    }



    @AfterEach
    void tearDown() throws Exception {
        Files.delete(path);
    }
}
