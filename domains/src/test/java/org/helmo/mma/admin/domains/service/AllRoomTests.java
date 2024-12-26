package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class AllRoomTests {
    Set<Room> setRoom;
    Set<IdRoom> idRoom;
    Room testRoom;
    Users allUsers;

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

        allUsers = new AllUser(Set.of(new User(new Matricule("Q230182"), new Email("j.doe@helmo.be"), "John Doe")));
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

    @Test
    void givenCorrectParamsAndOneEvent_whenCalInitSlotsCalandar_thenReturnTableurOfSloctOccupy() {
            // Étape 1 : Créer des slots disponibles
            List<LocalTime> slots = List.of(
                    LocalTime.of(9, 0),
                    LocalTime.of(10, 0),
                    LocalTime.of(11, 0),
                    LocalTime.of(12, 0),
                    LocalTime.of(13, 0),
                    LocalTime.of(14, 0)
            );

            // Étape 2 : Créer une date pour le test
            LocalDate date = LocalDate.of(2024, 10, 23);

            // Étape 3 : Créer une liste pour stocker les clés des salles
            List<String> keys = new ArrayList<>();

            // Étape 4 : Instancier AllRoom
            AllRoom rooms = new AllRoom(setRoom);

            // Étape 5 : Ajouter un événement qui occupe la salle LC1 de 10h à 12h
            Event event = new Event(
                    new IdRoom("LC1"),
                    new Matricule("Q230182"),
                    LocalDateTime.of(2024, 10, 23, 10, 0), // De 10h à 12h
                    LocalDateTime.of(2024, 10, 23, 12, 0), // Occupé jusqu'à 12h
                    "C'est un test",
                    "C'est un test"
            );

            rooms.addEventToRoom(event, new IdRoom("LC1"));

            // Étape 6 : Appeler la méthode initSlotsCalendar
            String[][] result = rooms.initSlotsCalendar(slots, keys, date);


            assertEquals(setRoom.size(), result.length);
            assertEquals(slots.size(), result[0].length);

             assertEquals("|  X  ", result[2][1]);
             assertEquals("|  X  ", result[2][2]);
    }

    @Test
    void givenCorrectParams_whenCalInitSlotsCalandar_thenReturnTableurOfSloctOccupy() {
        List<LocalTime> slots = List.of(
                LocalTime.of(9, 0),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0),
                LocalTime.of(12, 0),
                LocalTime.of(13, 0),
                LocalTime.of(14, 0)
        );
        LocalDate date = LocalDate.of(2024, 10, 23);
        List<String> keys = new ArrayList<>();
        AllRoom rooms = new AllRoom(setRoom);
        assertTrue(rooms.isAvailable(LocalDateTime.of(date, LocalTime.of(9, 0)), new IdRoom("LC1")));

        String[][] result = rooms.initSlotsCalendar(slots, keys, date);

        assertEquals(setRoom.size(), result.length);
        assertEquals(slots.size(), result[0].length);

        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                assertEquals("|     ", result[i][j], "Le créneau devrait être disponible pour la salle à l'index " + i + " et le slot à l'index " + j);
            }
        }

        assertEquals(4, keys.size(), "Le nombre de clés devrait être égal à 4");
        assertTrue(keys.contains("LC1"));
        assertTrue(keys.contains("LC2"));
        assertTrue(keys.contains("LB1"));
        assertTrue(keys.contains("LB2"));
    }

    @Test
    void givenValidData_whenCallGetEvent_thenReturnCorrectEvent() {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("Q230182"),
                LocalDateTime.of(2024, 10, 23, 10, 0),
                LocalDateTime.of(2024, 10, 23, 12, 0),
                "C'est un test",
                "Description de l'événement"
        );
        testRoom = setRoom.stream().filter(r -> r.getIdString().equals("LC1")).findFirst().orElse(null);
        if (testRoom != null) {
            testRoom.add(event);
        }
        String[] data = {"2024-10-23", "LC1", "11:00"};
        List<String> services = new ArrayList<>();
        AllRoom rooms = new AllRoom(setRoom);

        String result = rooms.getEvent(data, allUsers, services);
        String expected =
                """
                
                Salle: Learning Center 1 (Cap. 20)
                2024-10-23, de 10 h 00 a 12 h 00
                Description: Description de l'événement
                Responsable: John Doe (Q230182, j.doe@helmo.be)
                """;

        assertEquals(expected, result);
    }

}
