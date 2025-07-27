package org.helmo.mma.admin.infrastructures.repository.service;

import net.fortuna.ical4j.data.CalendarBuilder;
import net.fortuna.ical4j.data.ParserException;
import net.fortuna.ical4j.model.Calendar;
import net.fortuna.ical4j.model.Property;
import net.fortuna.ical4j.model.component.CalendarComponent;
import net.fortuna.ical4j.model.component.VEvent;
import net.fortuna.ical4j.model.parameter.Cn;
import net.fortuna.ical4j.model.property.*;
import net.fortuna.ical4j.model.property.immutable.ImmutableVersion;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.infrastructures.dto.EventDto;

import java.io.BufferedReader;
import java.io.IOException;
import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service qui crée le calendrier d'évenement à partir du ical4j
 */
public class IcsEventService {
    /**
     * Crée un Vevent qui représent l'évenement à ajouter au calendrier
     * @param event l'évenement
     * @param username le nom
     * @param email l'email de l'utilisateur
     * @return un Vevent à ajouter au calendrier
     */
    public VEvent addEvent(Event event, String  username, String email) {
        VEvent meeting = new VEvent();
        Organizer booker = getOrganizer(username, email);
        meeting.add(getUid(event));
        meeting.add(booker);
        meeting.add(new DtStart<>(formatDate(event.start())));
        meeting.add(new DtEnd<>(formatDate(event.end())));
        meeting.add(new Summary(event.summary()));
        meeting.add(new Description(event.summary()));
        meeting.add(new Location(event.idRoom().getId()));

        return meeting;

    }

    public VEvent addEventWithServices(Event event, String  username, String email, List<String> services) {
        var vEvent = addEvent(event, username, email);
        vEvent.add(new Resources(services));

        return vEvent;
    }

    /**
     * Crée le calendrier si le fichier n'existe pas
     *
     * @return le calendrier
     */
    public Calendar createCalendar() {
        Calendar calendar = new Calendar();
        calendar.add(new ProdId("-//MMA//Calendar App//FR"));
        calendar.add(ImmutableVersion.VERSION_2_0);

        return calendar;
    }


    /**
     * initialise le calendrier si le fichier existe
     *
     * @param fileCalandar le fichier
     * @return le calendrier
     * @throws IOException lancé si un erreur de lecture est survenue
     * @throws ParserException lancé si une erreur est lancé dans la construction du calendrier
     */
    public Calendar initCalandar(BufferedReader fileCalandar) throws IOException, ParserException {
        CalendarBuilder builder = new CalendarBuilder();
        return builder.build(fileCalandar);
    }

    /**
     * Extrait les events de fichier
     *
     * @param fileCalandar le fichier calendrier
     * @param events une collection vide d'events
     * @throws IOException lancé si une erreur de lecture est survenue
     * @throws ParserException lancé si une erreur est lancé dans la construction des events
     */
    public void extractEventFile(BufferedReader fileCalandar, Set<Event> events) throws IOException, ParserException {
        CalendarBuilder builder = new CalendarBuilder();
        Calendar calendar = builder.build(fileCalandar);

        List<CalendarComponent> vEvents = calendar.getComponents();

        for (CalendarComponent vEvent : vEvents) {
            EventDto event = createEventDto(vEvent);
            events.add(event.createEvent());
        }
    }

    public void extractEventFileWithServices(BufferedReader fileCalandar, Map<Event, List<String>> events) throws IOException, ParserException {
        CalendarBuilder builder = new CalendarBuilder();
        Calendar calendar = builder.build(fileCalandar);

        List<CalendarComponent> vEvents = calendar.getComponents();

        for (CalendarComponent vEvent : vEvents) {
            EventDto event = createEventDto(vEvent);
            List<Property> resourceProp = vEvent.getProperties("RESOURCES");
            List<String> services = new ArrayList<>();


            if (!resourceProp.isEmpty()) {
                String rawValue = resourceProp.getFirst().getValue();
                services = Arrays.stream(rawValue.split(","))
                        .map(String::trim)
                        .toList();
            }

            events.put(event.createEvent(), services);
        }
    }

    private EventDto createEventDto(CalendarComponent vEvent) {
        List<Property> vEventProperties = vEvent.getProperties();
        String[] idRoomMatricule = getIdRoomMatriculeFoirUID(
                String.valueOf(vEventProperties.get(1).getValue())
        );

        String idRoom = idRoomMatricule[0].toUpperCase();
        String  matricule = idRoomMatricule[1].toUpperCase();

        String dtStartString = vEventProperties.get(3).getValue();
        LocalDateTime dtStart = getLocalDateTime(dtStartString);

        String dtEndString = vEventProperties.get(4).getValue();
        LocalDateTime dtEnd = getLocalDateTime(dtEndString);

        String summary = vEventProperties.get(5).getValue();
        String title = vEventProperties.get(6).getValue();

        return new EventDto(idRoom, matricule, dtStart, dtEnd, title, summary);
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


    private static Organizer getOrganizer(String username, String email) {
        Organizer booker = new Organizer(URI.create("Mailto:" + email));
        booker.add(new Cn(username));
        return booker;
    }

    private Uid getUid(Event event) {
        return new Uid(String.format(
                "%s-%s-%s", event.idRoom().getId(), formatDate(LocalDateTime.now()) , event.matricule().getUserMatricule()));
    }

    private String formatDate(LocalDateTime date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'");
        return date.format(formatter);
    }
}
