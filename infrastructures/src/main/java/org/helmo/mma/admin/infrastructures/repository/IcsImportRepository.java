package org.helmo.mma.admin.infrastructures.repository;

import net.fortuna.ical4j.data.ParserException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.repository.ImportRepository;
import org.helmo.mma.admin.infrastructures.repository.service.IcsEventService;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class IcsImportRepository implements ImportRepository {
    private static final Logger LOGGER = LogManager.getLogger();
    private final IcsEventService icsEventService;

    public IcsImportRepository() {
        this.icsEventService = new IcsEventService();
    }

    @Override
    public Map<Event, List<String>> importEvents(String pathString) throws ReadException {
        Map<Event, List<String>> events = new HashMap<>();
        Path path = Paths.get(pathString);

        try (BufferedReader fileCalendar = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            icsEventService.extractEventFileWithServices(fileCalendar, events);
        } catch (IOException | ParserException e) {
            LOGGER.error(e.getMessage());
            throw new ReadException("Erreur dans la lecture de fichier ou le fichier n'existe pas", e.getCause());
        }

        return events;
    }
}
