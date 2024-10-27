package org.helmo.mma.admin.infrastructure.repository.service;

import net.fortuna.ical4j.model.Property;
import net.fortuna.ical4j.model.component.VEvent;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.infrastructures.repository.service.IcsEventService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class icsEventServiceTest {
    private IcsEventService icsEventService;

    @BeforeEach
    void setUp() {
        this.icsEventService = new IcsEventService();
    }
    @Test
    void givenCorrectEvent_whenCallAddEvent_thenReturnVevent() {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("Q230182"),
                LocalDateTime.of(2024, 10, 27, 10, 0),
                LocalDateTime.of(2024, 10, 27, 12, 0),
                "Meeting Summary",
                "Meeting Summary"
        );
        String username = "John Doe";
        String email = "j.doe@helmo.be";

        VEvent vEvent = icsEventService.addEvent(event, username, email);

        assertNotNull(vEvent);
        assertEquals("Meeting Summary", vEvent.getProperty(Property.SUMMARY).get().getValue());
        assertEquals(event.start().format(DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'")),
                vEvent.getProperty(Property.DTSTART).get().getValue());
        assertEquals(event.end().format(DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'")),
                vEvent.getProperty(Property.DTEND).get().getValue());
        assertEquals(email, vEvent.getProperties(Property.ORGANIZER).getLast().getValue().replace("Mailto:", ""));
    }
}
