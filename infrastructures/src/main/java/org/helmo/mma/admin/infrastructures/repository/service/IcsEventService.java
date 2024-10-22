package org.helmo.mma.admin.infrastructures.repository.service;

import net.fortuna.ical4j.data.CalendarBuilder;
import net.fortuna.ical4j.data.ParserException;
import net.fortuna.ical4j.model.Calendar;
import net.fortuna.ical4j.model.component.VEvent;
import net.fortuna.ical4j.model.parameter.Cn;
import net.fortuna.ical4j.model.property.Organizer;
import net.fortuna.ical4j.model.property.ProdId;
import net.fortuna.ical4j.model.property.Uid;
import net.fortuna.ical4j.model.property.immutable.ImmutableVersion;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;

import java.io.BufferedReader;
import java.io.IOException;
import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class IcsEventService {
    private static final Logger LOGGER = LogManager.getLogger();

    public void addEvent(Event event, String  username, String email) {
//       String evenName = event.summary();
//       LocalDateTime start = event.start();
//       LocalDateTime end = event.end();
        VEvent meeting = new VEvent();
        Organizer booker = getOrgizer(username, email);
        meeting.add(getUid(event));
        meeting.add(booker);

        LOGGER.debug(meeting);

    }

    public Calendar createCalendar() {
        Calendar calendar = new Calendar();
        calendar.add(new ProdId("-//MMA//Calendar App//FR"));
        calendar.add(ImmutableVersion.VERSION_2_0);

        return calendar;
    }


    public Calendar initCalandar(BufferedReader fileCalandar) throws IOException, ParserException {
        CalendarBuilder builder = new CalendarBuilder();
        return builder.build(fileCalandar);
    }

    private static Organizer getOrgizer(String username, String email) {
        Organizer booker = new Organizer(URI.create("Mailto:" + email));
        booker.add(new Cn(username));
        return booker;
    }

    private Uid getUid(Event event) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'");
        String date = LocalDateTime.now().format(formatter);

        return new Uid(event.getUid(date));
    }
}
