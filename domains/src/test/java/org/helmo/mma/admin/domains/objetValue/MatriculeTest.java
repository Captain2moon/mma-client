package org.helmo.mma.admin.domains.objetValue;

import org.helmo.mma.admin.domains.exception.MatriculeFormatException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

        assertTrue(result);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForSameMatricule_thenReturntrue() throws MatriculeFormatException {
        Matricule newMatricule1 = new Matricule("Q230182");

        boolean result = newMatricule1.equals(newMatricule1);

        assertTrue(result);
    }

}
