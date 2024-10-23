package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class AllRoomTests {
    Set<Room> setRoom;
    Set<IdRoom> idRoom;

    @BeforeEach
    public void setUp() {
        setRoom = new HashSet<>(Arrays.asList(
                new Room(new IdRoom("LC1"), "Learning Center 1", 20),
                new Room(new IdRoom("LC2"),  "Learning Center 2", 20),
                new Room(new IdRoom("LB1"), "Learning Box 1", 5),
                new Room(new IdRoom("LB2"), "Learning Box 2", 5)
        ));

        idRoom = Set.of(
                new IdRoom("LC1"),
                new IdRoom("LC2"),
                new IdRoom("LB1"),
                new IdRoom("LB2")
        );
    }

    @Test
    void givenSetFourUser_whenCallGetKeys_thenReturnIteratorMatricule() {
        AllRoom allRoom = new AllRoom(setRoom);
        Iterator<IdRoom> keys = allRoom.getKeys();
        Set<IdRoom> setKeys = new HashSet<>();
        keys.forEachRemaining(setKeys::add);

        boolean result = setKeys.equals(idRoom);

        assertTrue(result);
    }

    @Test
    void givenSetFiveUser_whenCallGetUser_thenReturnUser() {
        AllRoom users = new AllRoom(setRoom);
        IdRoom idRoom = new IdRoom("LC1");
        Room room1 =  new Room(new IdRoom("LC1"), "Learning Center 1", 20);

        Room result = users.getRoom(idRoom);

        assertEquals(room1, result);
    }

    @Test
    void givenExistIdRoom_whenCallIsKey_thenReturnTrue() {
        AllRoom room = new AllRoom(setRoom);

        boolean result = room.isKey("LC1");

        assertTrue(result);
    }

    @Test
    void givenNotNullEvent_whenCalladdEventToRoom_thenAddEventToRoom() {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("Q230182"),
                LocalDateTime.of(2024,10,23,16,0),
                LocalDateTime.of(2024,10,23,18,0),
                "C'est un test",
                "C'est un test"
        );
        AllRoom rooms = new AllRoom(setRoom);
        Room room = rooms.getRoom(new IdRoom("LC1"));

        rooms.addEventToRoom(event, new IdRoom("LC1"));
        boolean result = rooms.isAvailable(
                LocalDateTime.of(2024,10,23,16,0),
                new IdRoom("LC1")
        );

        assertFalse(result);
    }

    @Test
    void giventwoEvent_whenCallInitEventToRoom_thenAddEventsToRoom() {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("Q230182"),
                LocalDateTime.of(2024,10,23,16,0),
                LocalDateTime.of(2024,10,23,18,0),
                "C'est un test",
                "C'est un test"
        );
        Event event2 = new Event(
                new IdRoom("LB2"),
                new Matricule("Q230182"),
                LocalDateTime.of(2024,10,23,10,0),
                LocalDateTime.of(2024,10,23,14,0),
                "C'est un test",
                "C'est un test"
        );
        Set<Event> events = new HashSet<>();
        events.add(event);
        events.add(event2);

        AllRoom rooms = new AllRoom(setRoom);
        Room room = rooms.getRoom(new IdRoom("LC1"));
        Room room2 = rooms.getRoom(new IdRoom("LB2"));

        rooms.initEventToRoom(events);
        boolean result = rooms.isAvailable(
                LocalDateTime.of(2024,10,23,16,0),
                new IdRoom("LC1")
        );

        boolean result2 = rooms.isAvailable(
                LocalDateTime.of(2024,10,23,11,0),
                new IdRoom("LB2")
        );

        assertFalse(result);
        assertFalse(result2);
    }

    @Test
    void whenCallgetRoomsCount_thenReturnCountOfRooms() {
        AllRoom allRoom = new AllRoom(setRoom);

        int result = allRoom.getRoomsCount();

        assertEquals(setRoom.size(), result);
    }
}
