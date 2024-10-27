package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservationSearchRequestTests {
    private Rooms allRoom;
    private ReservationSearchRequest reservationSearchRequest;

    @BeforeEach
    public void setUp() {
        Set<Room> rooms = new HashSet<>();
        Room room1 = new Room(new IdRoom("LC2"), "Learning Center 2", 20);
        Room room2 = new Room(new IdRoom("LC1"), "Learning Center 2", 20);

        room1.add(new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2024,10,28,8,0),
                LocalDateTime.of(2024,10,28,11,0),
                "C'est un test",
                "C'est un test"
        ));
        rooms.add(room1);
        rooms.add(room2);

        // Initialisation de AllRoom avec la salle
        allRoom = new AllRoom(rooms);
        reservationSearchRequest = new ReservationSearchRequest(allRoom);
    }

    @Test
    void givenCorrectData_whenCallFindAvailableRooms_thenReturnListOfAvailableRooms() {
        String[] searchParams = {"2024-10-28", "16", "6"};
        List<String[]> resultsList = List.of(
                new String[]{"LC2", "2024-10-28", "11:00", "17:00"},
                new String[]{"LC1", "2024-10-28", "08:00", "17:00"},
                new String[]{"LC2", "2024-10-29", "08:00", "17:00"},
                new String[]{"LC1", "2024-10-29", "08:00", "17:00"},
                new String[]{"LC2", "2024-10-30", "08:00", "17:00"}
        );

        List<String[]> results = reservationSearchRequest.findAvailableRooms(searchParams);

        assertEquals(5, results.size());
        for (int i = 0; i < results.size(); i++) {
            assertArrayEquals(resultsList.get(i), results.get(i));
        }
    }
}