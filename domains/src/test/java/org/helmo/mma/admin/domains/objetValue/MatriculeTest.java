package org.helmo.mma.admin.domains.objetValue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MatriculeTest {

    @Test
    void givenStringFormatRight_whenCallGetMatricule_thenReturnMatricule() {
        Matricule newMatricule = new Matricule("Q230182");

        Matricule matricule = newMatricule.getMatricule();

        assertEquals(newMatricule.toString(), matricule.toString());
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForTwoSameMatricule_thenReturnTrue() {
        Matricule newMatricule1 = new Matricule("Q230182");
        Matricule newMatricule2 = new Matricule("Q230182");

        boolean result = newMatricule1.equals(newMatricule2);

        assertTrue(result);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForSameMatricule_thenReturntrue() {
        Matricule newMatricule1 = new Matricule("Q230182");

        boolean result = newMatricule1.equals(newMatricule1);

        assertTrue(result);
    }

}
