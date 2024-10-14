package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.when;

public class RoomTest {
    @Mock
    private IdRoom id;

    private String name;
    private int capacity;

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
}
