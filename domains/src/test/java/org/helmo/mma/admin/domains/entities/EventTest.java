package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class EventTest {
    private Event event;

    @BeforeEach
    public void setUp() {
        String[] data = {
            "LC1",
            "Q230182",
                LocalDateTime.of(2024,10,23,14,0).toString(),
                LocalDateTime.of(2024,10,23,16,0).toString(),
            "C'est un test",
            "20"
        };

        Reservation reservation = new Reservation(data);

        this.event = new Event(reservation);
    }

    @Test
    void givenCorrectData_whenCallEqualsTwoEventnoSameConstruct_theReturnTrue() {
        Event newEvent = new Event(
                new IdRoom("LC1"),
                new Matricule("Q230182"),
                LocalDateTime.of(2024,10,23,14,0),
                LocalDateTime.of(2024,10,23,16,0),
                "C'est un test",
                "C'est un test"
        );

        boolean result = event.equals(newEvent);

        assertTrue(result);
    }
}
