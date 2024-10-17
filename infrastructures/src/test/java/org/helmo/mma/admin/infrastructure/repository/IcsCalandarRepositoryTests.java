package org.helmo.mma.admin.infrastructure.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

public class IcsCalandarRepositoryTests {
    Path path;

    @BeforeEach
    public void setUp() {
        this.path = Paths.get("src/test/resources/calandar.ics");
    }

    @Test
    void givenCorrectPath_whenCallWriteEvent_thenAddEventInFile() {
        IcsCalandarRepository
    }
}
