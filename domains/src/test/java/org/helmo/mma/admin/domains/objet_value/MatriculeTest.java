package org.helmo.mma.admin.domains.objet_value;

import org.helmo.mma.admin.domains.exception.MatriculeFormatException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MatriculeTest {
    private Matricule matricule;
    private String matriculeString;

    @BeforeEach
    void setUp() {
        this.matriculeString = "Q230182";
        this.matricule = new Matricule("Q230182");
    }

    @Test
    void givenStringFormatRight_whenCallGetMatricule_thenReturnMatricule(){
        String matriculeStr = matricule.getUserMatricule();

        assertEquals(matriculeString, matriculeStr);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForTwoSameMatricule_thenReturnTrue() {
        Matricule newMatricule2 = new Matricule("Q230182");

        boolean result = matricule.equals(newMatricule2);
        boolean result2 = newMatricule2.equals(matricule);

        assertTrue(result);
        assertTrue(result2);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForSameMatricule_thenReturntrue(){
        boolean result = matricule.equals(matricule);

        assertTrue(result);
    }


    @Test
    void givenTwoDifferentMatricule_whenCallEquals_thenReturnFalse() {
        Matricule newMatricule2 = new Matricule("Q230100");

        boolean result = matricule.equals(newMatricule2);

        assertFalse(result);
    }

    @Test
    void givenRighEmail_whenCallEqualsWithNull_thenReturnFalse(){
        boolean result = matricule.equals(null);

        assertFalse(result);
    }

    @Test
    void givenEmptyString_whenCreateMatricule_thenReturnMatriculeFormatException() {
        assertThrows(MatriculeFormatException.class, () -> new Matricule(""));
    }

    @Test
    void givenIncorrectStringFormat_whenCreateMatricule_thenReturnMatriculeFormatException() {
        assertThrows(MatriculeFormatException.class, () -> new Matricule("Q23018"));
    }

    @Test
    void givenNullString_whenCreateMatricule_thenReturnMatriculeFormatException() {
        assertThrows(MatriculeFormatException.class, () -> new Matricule(null));
    }

    @Test
    void giventRightEmail_whenCallHashCode_thenReturnHashCode() {
        Matricule newMatricule = new Matricule(this.matriculeString);
        int result = newMatricule.hashCode();

        int value = matricule.hashCode();

        assertEquals(result, value);
    }

}
