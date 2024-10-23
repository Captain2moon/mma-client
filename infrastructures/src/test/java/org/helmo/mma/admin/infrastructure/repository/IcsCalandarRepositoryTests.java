package org.helmo.mma.admin.infrastructure.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.CreateFileException;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.infrastructures.repository.IcsCalandarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IcsCalandarRepositoryTests {
    Path path;
    private static final Logger LOGGER = LogManager.getLogger();

    @BeforeEach
    public void setUp() throws IOException {
        this.path = Paths.get("src/test/resources/calandar.ics");

        if (!Files.exists(this.path)) {
            Files.createFile(Path.of(path.toString()));
        }
    }

    @Test
    void givenCorrectPath_whenCallReadEvent_thenAddEventInFile() throws ReadFileException, IOException, CreateFileException {
        IcsCalandarRepository calandarRepository = new IcsCalandarRepository(path);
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
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("P070039"),
                LocalDateTime.of(2024, 9, 15, 9, 0),
                LocalDateTime.of(2024, 9, 15, 10, 0),
                "Présentation des nouveaux, de l'UE, des modalités.",
                "Réunion kickoff pour l'AI"
                );

        Set<Event> events = calandarRepository.readRepository();

        LOGGER.debug(event);
        LOGGER.debug(events);

        assertEquals(1, events.size());
        assertTrue(events.contains(event));


    }
}
