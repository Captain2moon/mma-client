package org.helmo.mma.admin.domains.objetValue;

import org.helmo.mma.admin.domains.exception.MatriculeFormatException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MatriculeTest {

    @Test
    void givenStringFormatRight_whenCallGetMatricule_thenReturnMatricule() throws MatriculeFormatException {
        Matricule newMatricule = new Matricule("Q230182");

        String matricule = newMatricule.getMatricule();

        assertEquals(newMatricule.getMatricule(), matricule);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForTwoSameMatricule_thenReturnTrue() throws MatriculeFormatException {
        Matricule newMatricule1 = new Matricule("Q230182");
        Matricule newMatricule2 = new Matricule("Q230182");

        boolean result = newMatricule1.equals(newMatricule2);
        boolean result2 = newMatricule2.equals(newMatricule1);

        assertTrue(result);
        assertTrue(result2);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForThreeSameMatricule_thenReturnTrue() throws MatriculeFormatException {
        Matricule newMatricule1 = new Matricule("Q230182");
        Matricule newMatricule2 = new Matricule("Q230182");
        Matricule newMatricule3 = new Matricule("Q230182");

        boolean result = newMatricule1.equals(newMatricule2);
        boolean result2 = newMatricule2.equals(newMatricule3);
        boolean result3 = newMatricule1.equals(newMatricule3);

        assertTrue(result);
        assertTrue(result2);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForSameMatricule_thenReturntrue() throws MatriculeFormatException {
        Matricule newMatricule1 = new Matricule("Q230182");

        boolean result = newMatricule1.equals(newMatricule1);

        assertTrue(result);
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
    void givenTwoDifferentMatricule_whenCallEquals_thenReturnFalse() throws MatriculeFormatException {
        Matricule newMatricule1 = new Matricule("Q230182");
        Matricule newMatricule2 = new Matricule("Q230100");

        boolean result = newMatricule1.equals(newMatricule2);

        assertFalse(result);
    }

//    @Test
//    void givenTwoDifferentObjetc_whenCallEquals_thenReturnFalse() throws MatriculeFormatException {
//        Matricule newMatricule1 = new Matricule("Q230182");
//        User newUser = new User();
//
//        boolean result = newMatricule1.equals(newUser);
//
//        assertFalse(result);
//    }

}
