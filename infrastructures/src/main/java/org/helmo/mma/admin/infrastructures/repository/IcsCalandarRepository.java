package org.helmo.mma.admin.infrastructures.repository;

import net.fortuna.ical4j.data.CalendarBuilder;
import net.fortuna.ical4j.data.ParserException;
import net.fortuna.ical4j.model.*;
import net.fortuna.ical4j.model.Calendar;
import net.fortuna.ical4j.model.component.CalendarComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.calendarRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Classe qui gére le fichier ics du calendrier
 *
 * @author Jason Engels
 * @version 1.0
 */
public class IcsCalandarRepository implements calendarRepository {
    private static final Logger LOGGER = LogManager.getLogger();
    private final Path path;

    /**
     * Inisialiser un IcsCalandareRepository
     *
     * @param path le path du fichier
     */
    public IcsCalandarRepository(Path path) {
        this.path = path;
    }

    @Override
    public Set<Event> readRepository() throws ReadFileException {
        Set<Event> events = new HashSet<>();


        try (BufferedReader fileCalandar = Files.newBufferedReader(path)){
            CalendarBuilder builder = new CalendarBuilder();
            Calendar calendar = builder.build(fileCalandar);

            List<CalendarComponent> vEvents = calendar.getComponents();

            for (CalendarComponent vEvent : vEvents) {
                Event event = createEvent(vEvent);
                events.add(event);
            }

        } catch (IOException | ParserException e) {
            throw new ReadFileException(
                    "Erreur dans la lecture de fichier ou le fichier n'existe pas", e.getCause()
            );
        }

        return events;
    }

    private Event createEvent(CalendarComponent vEvent) {
        List<Property> vEventProperties = vEvent.getProperties();
        String[] idRoomMatricule = getIdRoomMatriculeFoirUID(
                String.valueOf(vEventProperties.getFirst().getValue())
        );

        IdRoom idRoom = new IdRoom(idRoomMatricule[0].toUpperCase());
        Matricule matricule = new Matricule(idRoomMatricule[1].toUpperCase());

        String dtStartString = vEventProperties.get(3).getValue();
        LocalDateTime dtStart = getLocalDateTime(dtStartString);

        String dtEndString = vEventProperties.get(4).getValue();
        LocalDateTime dtEnd = getLocalDateTime(dtEndString);

        String summary = vEventProperties.get(5).getValue();
        String title = vEventProperties.get(6).getValue();

        return new Event(idRoom, matricule, dtStart, dtEnd, title, summary);
    }

    private LocalDateTime getLocalDateTime(String dtStart) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'");

        return LocalDateTime.parse(dtStart, formatter);
    }

    private String[] getIdRoomMatriculeFoirUID(String UId) {
        String[] uidSplit = UId.split("-");
        String[] idRoomMatricule = new String[2];

        idRoomMatricule[0] = uidSplit[0];
        idRoomMatricule[1] = uidSplit[2];

        return idRoomMatricule;
    }
}
