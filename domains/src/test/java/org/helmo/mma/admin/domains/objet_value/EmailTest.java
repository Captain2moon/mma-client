package org.helmo.mma.admin.domains.objet_value;

import org.helmo.mma.admin.domains.exception.EmailFormatException;
import org.helmo.mma.admin.domains.exception.MatriculeFormatException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EmailTest {
    private String email;

    @BeforeEach
    void setUp() {
       this.email = "j.engels@helmo.be";
    }

    @Test
    void givenRightFormatString_whenCallGetEmail_thenReturnEmailString() throws EmailFormatException {
        Email email1 = new Email(this.email);

        String emailStr = email1.getUserEmail();

        assertEquals(email, emailStr);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForTwoSameEmail_thenReturnTrue() throws EmailFormatException {
        Email newEmail = new Email(this.email);
        Email newEmail2 = new Email("j.engels@helmo.be");

        boolean result = newEmail.equals(newEmail2);
        boolean result2 = newEmail2.equals(newEmail);

        assertTrue(result);
        assertTrue(result2);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForSameEmail_thenReturntrue() throws MatriculeFormatException {
        Email newEmail = new Email(this.email);

        boolean result = newEmail.equals(newEmail);

        assertTrue(result);
    }

    @Test
    void givenEmptyString_whenCreateEmail_thenReturnEmailFormatException() {
        assertThrows(EmailFormatException.class, () -> new Email(""));
    }

    @Test
    void givenIncorrectStringFormat_whenCreateEmail_thenReturnEmailFormatException() {
        assertThrows(EmailFormatException.class, () -> new Email("j.engels@student.helmo.be"));
    }

    @Test
    void givenNullString_whenCreateEmail_thenReturnEmailFormatException() {
        assertThrows(EmailFormatException.class, () -> new Email(null));
    }

    @Test
    void givenTwoDifferentMatricule_whenCallEquals_thenReturnFalse() throws MatriculeFormatException {
        Email newEmail = new Email(this.email);
        Email newEmail2 = new Email("j.dupont@helmo.be");

        boolean result = newEmail.equals(newEmail2);

        assertFalse(result);
    }
}
