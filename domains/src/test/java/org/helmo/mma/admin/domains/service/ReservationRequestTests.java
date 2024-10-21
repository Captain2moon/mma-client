package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Reservation;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReservationRequestTests {
    AllRoom allRoom;

    @BeforeEach
    public void setUp() {
        Set<Room> rooms = new HashSet<>();
        rooms.add(
                new Room(new IdRoom("LC1"), "Learning Center 1", 20)
        );

        this.allRoom = new AllRoom(rooms);
    }

//    @Test
//    void givenCorrectData_whenCallCanBook_thenReturnTrue() {
//        ReservationRequest request = new ReservationRequest(new IdRoom("LC1"), LocalDate.now(),
//                LocalTime.of(8, 0), LocalTime.of(9,0));
//
//        Reservation reservation = new Reservation(new IdRoom("LC1"), new Matricule("Q230182"),
//                LocalDateTime.of(2024,10,21,8,0),
//                LocalDateTime.of(2024,10,21,9,0),
//                "c'est un test", 5);
//
//        boolean result = request.canBook(reservation, allRoom);
//
//        assertTrue(result);
//    }
}
