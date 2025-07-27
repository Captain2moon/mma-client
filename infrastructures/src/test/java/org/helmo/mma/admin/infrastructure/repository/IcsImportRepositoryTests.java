package org.helmo.mma.admin.infrastructure.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.infrastructures.repository.IcsImportRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IcsImportRepositoryTests {
    private IcsImportRepository importRepo;

    @BeforeEach
    public void setUp() {
        importRepo = new IcsImportRepository();
    }

    @Test
    public void givenCorrectPath_whanCallImportMethode_thenGetTwoEvent() throws Exception {
        String path = "src/test/resources/importExampleTests.ics";

        Map<Event, List<String>> events = importRepo.importEvents(path);

        assertEquals(2, events.size());
    }
}
