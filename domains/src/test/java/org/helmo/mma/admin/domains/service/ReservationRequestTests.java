package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Reservation;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReservationRequestTests {
    private Rooms allRoom;
    private ReservationRequest request;
    private String[] data;

    @BeforeEach
    public void setUp() {
        Set<Room> rooms = new HashSet<>();

        rooms.add(new Room(new IdRoom("LC2"), "Learning Center 2", 20));
        this.allRoom = new AllRoom(rooms);
        this.data = new String[]{
                "LC2",
                "Q230182",
                LocalDateTime.of(2024, 10, 24, 10, 0).toString(),
                LocalDateTime.of(2024, 10, 24, 11, 0).toString(),
                "C'est un test",
                "4"
        };

        this.request = new ReservationRequest(data);
    }

    @Test
    void givenReservationNoOccupy_whenCallCanBook_thenReturnTrue() {
        Reservation reservation = new Reservation(data);

        boolean result = request.canBook(reservation, allRoom);

        assertTrue(result);
    }
}
