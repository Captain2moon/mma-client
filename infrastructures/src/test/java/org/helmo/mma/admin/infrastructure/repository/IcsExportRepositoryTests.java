package org.helmo.mma.admin.infrastructure.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.IdEvent;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.infrastructures.repository.IcsExportRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IcsExportRepositoryTests {
    private IcsExportRepository exportRepository;

    @BeforeEach
    public void setUp() throws Exception {
        this.exportRepository = new IcsExportRepository();
    }

    @Test
    public void testExportCreatesValidIcsFile() throws Exception {
        Matricule mat = new Matricule("Q230182");
        User user = new User(mat, new Email("j.engels@helmo.be"), "Jason Engels");
        Event event = new Event(
                new IdRoom("LC2"),
                mat,
                LocalDateTime.of(2030, 7, 1, 10, 0),
                LocalDateTime.of(2030, 7, 1, 11, 0),
                "c'est un test",
                "c'est un test"
        );
        List<String> services = List.of("service1", "service2", "service3");

        Path outputFile = Paths.get("src", "test", "resources", "icsExportRepositoryTests.ics");

        exportRepository.export(List.of(event), Map.of(mat, user), Map.of(new IdEvent(event.idRoom(), event.start()), services), outputFile.toString());

        assertTrue(Files.exists(outputFile));
        String content = Files.readString(outputFile);
        assertFalse(content.isBlank());
        assertTrue(content.contains("BEGIN:VEVENT"));
        assertTrue(content.contains("SUMMARY:c'est un test"));
        assertTrue(content.contains("LOCATION:LC2"));
    }
}
