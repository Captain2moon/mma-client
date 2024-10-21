package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.IDN;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AllRoomTests {
    Set<Room> rooms;
    Set<IdRoom> idRoom;

    @BeforeEach
    public void setUp() {
        rooms = new HashSet<>(Arrays.asList(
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
        AllRoom allRoom = new AllRoom(rooms);
        Iterator<IdRoom> keys = allRoom.getKeys();
        Set<IdRoom> setKeys = new HashSet<>();
        keys.forEachRemaining(setKeys::add);

        boolean result = setKeys.equals(idRoom);

        assertTrue(result);
    }

    @Test
    void givenSetFiveUser_whenCallGetUser_thenReturnUser() {
        AllRoom users = new AllRoom(rooms);
        IdRoom idRoom = new IdRoom("LC1");
        Room room1 =  new Room(new IdRoom("LC1"), "Learning Center 1", 20);

        Room result = users.getRoom(idRoom);

        assertEquals(room1, result);
    }

    @Test
    void givenExistIdRoom_whenCallIsKey_thenReturnTrue() {
        AllRoom room = new AllRoom(rooms);

        boolean result = room.isKey("LC1");

        assertTrue(result);
    }
}
