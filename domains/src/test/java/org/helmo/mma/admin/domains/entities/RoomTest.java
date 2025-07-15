package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

public class RoomTest {
    @Mock
    private IdRoom id;

    private Room room;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        when(id.getId()).thenReturn("LC1");

        room = new Room(id, "Learning Center 1", 20);
    }

    @Test
    void givenRightParameter_whenCallEqualsForSameRoom_thenReturnTrue() {
        boolean result = room.equals(room);

        assertTrue(result);
    }

    @Test
    void givenRightParameter_whenCallEqualsForTwoSameRoom_thenReturnTrue() {
        Room room2 = new Room(id, "Learning Center 1", 20);

        boolean result = room.equals(room2);
        boolean oppResult = room2.equals(room);

        assertTrue(result);
        assertTrue(oppResult);

    }

    @Test
    void givenRightParameter_whenCallEqualsForDifferentRoom_thenReturnFalse() {
        Room room2 = new Room(new IdRoom("LC2"), "Learning Center 1", 20);

        boolean result = room2.equals(room);
        boolean oppResult = room.equals(room2);

        assertFalse(result);
        assertFalse(oppResult);
    }

    @Test
    void givenRightParameter_whenCallEqualsForDifferentObject_thenReturnFalse() {
        String roomStr = "Room(IdRoom: LC1, Name: Learning Center 1, Capacity: 20)";

        boolean result = roomStr.equals(room);

        assertFalse(result);
    }

    @Test
    void givenRighParameterAndNullObject_whenCallEqualsForRoomAndNull_thenReturnFalse() {
        boolean result = room.equals(null);

        assertFalse(result);
    }

    @Test
    void givenRightParameter_whenCallToString_thenReturnRoomStringFormat() {
        String expected = "Room(IdRoom: LC1, Name: Learning Center 1, Capacity: 20)";

        String result = room.toString();

        assertEquals(expected, result);
    }

    @Test
    void givenRightParameter_whenCallHashCode_thenReturnRoomHashCode() {
        Room newRoom = new Room(id, "Learning Center 1", 20);
        int hashCodeExpected = newRoom.hashCode();

        int hashCode = room.hashCode();

        assertEquals(hashCodeExpected, hashCode);
    }

    @Test
    void givenEvent_whenCallAdd_thenAddEvent() {
        Event event = new Event(id, new Matricule("Q230182"),
                LocalDateTime.of(2024,10,20,18,0),
                LocalDateTime.of(2024,10,20,20,0),
                "Test",
                "c'est un test");

        Room spyRoom = spy(room);

        spyRoom.add(event);

        verify(spyRoom, times(1)).add(event);
    }

    @Test
    void givenDateBeforeEvent_whenCallIsAvailable_thenReturnTrue() {
        Event event = new Event(id, new Matricule("Q230182"),
                LocalDateTime.of(2024,10,20,18,0),
                LocalDateTime.of(2024,10,20,20,0),
                "Test",
                "c'est un test");
        room.add(event);

        boolean isAvailabele = room.isAvailable( LocalDateTime.of(2024,10,20,17,0));

        assertTrue(isAvailabele);
    }

    @Test
    void givenCorrectId_whenCallGetId_thenReturnStringIdRoom() {
        when(id.getId()).thenReturn("LC1");

        String idRoom = room.getIdString();

        verify(id, times(1)).getId();
        assertEquals(idRoom, "LC1");
    }

    @Test
    void givenSmallUserThenRoom_thenCallcanOccupy_thenReturnTrue() {
        boolean result = room.canOccupy(7);

        assertTrue(result);
    }

    @Test
    void givenEvent9h10h_whenCallGetPeriodeFor6_thenReturnOnePeriodes() {
        room.add(new Event(
                new IdRoom("LC1"),
                new Matricule("Q230182"),
                LocalDateTime.of(LocalDate.now(), LocalTime.of(9,0)),
                LocalDateTime.of(LocalDate.now(), LocalTime.of(10,0)),
                "c'est un test",
                "c'est un test"
        ));
        List<LocalTime[]> periodes;

        periodes = room.getPeriode(6, LocalDate.now());

        assertEquals(1, periodes.size());
    }

    @Test
    void givenEventInAndOutPeriod_whenCallGetAllEventsInPeriod_thenReturnSortedFilteredList() {
        Event eventBefore = new Event(
                new IdRoom("LC1"),
                new Matricule("Q230182"),
                LocalDateTime.of(2024, 10, 10, 10, 0),
                LocalDateTime.of(2024, 10, 10, 12, 0),
                "Before period",
                "Hors période"
        );

        Event eventInPeriod1 = new Event(
                new IdRoom("LC1"),
                new Matricule("Q230183"),
                LocalDateTime.of(2024, 10, 15, 9, 0),
                LocalDateTime.of(2024, 10, 15, 11, 0),
                "Inside period 1",
                "Dans la période"
        );

        Event eventInPeriod2 = new Event(
                new IdRoom("LC1"),
                new Matricule("Q230184"),
                LocalDateTime.of(2024, 10, 18, 14, 0),
                LocalDateTime.of(2024, 10, 18, 16, 0),
                "Inside period 2",
                "Dans la période"
        );

        Event eventAfter = new Event(
                new IdRoom("LC1"),
                new Matricule("Q230185"),
                LocalDateTime.of(2024, 10, 25, 10, 0),
                LocalDateTime.of(2024, 10, 25, 12, 0),
                "After period",
                "Hors période"
        );

        room.add(eventBefore);
        room.add(eventInPeriod2);
        room.add(eventInPeriod1);
        room.add(eventAfter);

        List<Event> eventsInPeriod = room.getAllEventsInPeriod(
                LocalDate.of(2024, 10, 14),
                LocalDate.of(2024, 10, 20)
        );

        assertEquals(2, eventsInPeriod.size());
        assertEquals(eventInPeriod1, eventsInPeriod.get(0));
        assertEquals(eventInPeriod2, eventsInPeriod.get(1));
    }
}
