package org.helmo.mma.admin.infrastructures.repository;

import net.fortuna.ical4j.data.ParserException;
import net.fortuna.ical4j.model.Calendar;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.CreateFileException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.infrastructures.repository.service.IcsEventService;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Classe qui gére le fichier ics du calendrier
 *
 * @author Jason Engels
 * @version 1.0
 */
public class IcsCalendarRepository implements CalendarRepository {
    private static final Logger LOGGER = LogManager.getLogger();
    private final Path path;
    private Calendar calendar;
    private final IcsEventService icsEventService;

    /**
     * Initialiser un IcsCalandareRepository
     *
     * @param path le path du fichier
     */
    public IcsCalendarRepository(Path path) throws CreateFileException, ReadException {
        this.path = path;
        this.icsEventService = new IcsEventService();

        if (!Files.exists(path)) {
            try {
                Files.createFile(path);
                this.calendar = icsEventService.createCalendar();
                writeRepository();
            } catch (IOException | WriteFileException e) {
                throw new CreateFileException("Erreur dans la création du fichier", e.getCause());
            }
        } else {
            readCalendar();
        }
    }

    @Override
    public void addEvent(Event event, String username, String email) throws WriteFileException {
        this.calendar.add(this.icsEventService.addEvent(event, username, email));
        writeRepository();
    }

    private void writeRepository() throws WriteFileException {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write(calendar.toString());
        } catch (IOException e) {
            LOGGER.error("Erreur da l'écriture du fichier");
            throw new WriteFileException("Erreur da l'écriture du fichier");
        }
    }

    @Override
    public Set<Event> read() throws ReadException {
        Set<Event> events = new HashSet<>();


        try (BufferedReader fileCalandar = Files.newBufferedReader(path, StandardCharsets.UTF_8)){
                icsEventService.extractEventFile(fileCalandar, events);
        } catch (IOException | ParserException e) {
            throw new ReadException(
                    "Erreur dans la lecture de fichier ou le fichier n'existe pas", e.getCause()
            );
        }

        return events;
    }

    private void readCalendar() throws ReadException {
        try (BufferedReader fileCalandar = Files.newBufferedReader(path)) {
            if (fileCalandar.ready()) {
                this.calendar = this.icsEventService.initCalandar(fileCalandar);
            }
        } catch (IOException | ParserException e) {
            throw new ReadException(
                    "Erreur dans la lecture de fichier ou le fichier n'existe pas", e.getCause()
            );
        }
    }
}
