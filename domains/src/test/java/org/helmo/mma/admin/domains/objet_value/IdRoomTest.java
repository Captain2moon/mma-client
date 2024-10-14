package org.helmo.mma.admin.domains.objet_value;

import org.helmo.mma.admin.domains.exception.IdFormatException;
import org.helmo.mma.admin.domains.exception.MatriculeFormatException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IdRoomTest {
    private IdRoom id;
    private String idString;

    @BeforeEach
    void setUp() {
        this.idString = "LC1";
        this.id = new IdRoom(idString);
    }

    @Test
    void givenStringFormatRight_whenCallGetMatricule_thenReturnMatricule(){
        String idStr = id.getId();

        assertEquals(idString, idStr);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForTwoSameMatricule_thenReturnTrue(){
        IdRoom id2 = new IdRoom(idString);

        boolean result = id.equals(id2);
        boolean result2 = id2.equals(id);

        assertTrue(result);
        assertTrue(result2);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForSameMatricule_thenReturntrue() {
        boolean result = id.equals(id);

        assertTrue(result);
    }


    @Test
    void givenTwoDifferentMatricule_whenCallEquals_thenReturnFalse(){
        IdRoom id2 = new IdRoom("LC2");

        boolean result = id.equals(id2);

        assertFalse(result);
    }

    @Test
    void givenRighEmail_whenCallEqualsWithNull_thenReturnFalse(){
        boolean result = id.equals(null);

        assertFalse(result);
    }

    @Test
    void givenEmptyString_whenCreateMatricule_thenReturnMatriculeFormatException() {
        assertThrows(IdFormatException.class, () -> new IdRoom(""));
    }

    @Test
    void givenIncorrectStringFormat_whenCreateMatricule_thenReturnMatriculeFormatException() {
        assertThrows(IdFormatException.class, () -> new IdRoom("lc2"));
    }

    @Test
    void givenNullString_whenCreateMatricule_thenReturnMatriculeFormatException() {
        assertThrows(IdFormatException.class, () -> new IdRoom(null));
    }

    @Test
    void giventRightEmail_whenCallHashCode_thenReturnHashCode() {
        IdRoom newId = new IdRoom(this.idString);
        int result = newId.hashCode();

        int value = id.hashCode();

        assertEquals(result, value);
    }

}
