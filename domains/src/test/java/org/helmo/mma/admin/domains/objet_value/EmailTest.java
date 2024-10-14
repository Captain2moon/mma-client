package org.helmo.mma.admin.domains.objet_value;

import org.helmo.mma.admin.domains.exception.EmailFormatException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EmailTest {
    private String emailStr;

    private Email email;

    @BeforeEach
    void setUp() {
       this.emailStr = "j.engels@helmo.be";

       this.email = new Email(this.emailStr);
    }

    @Test
    void givenRightFormatString_whenCallGetEmail_thenReturnEmailString() {
        String emailStr = email.getUserEmail();

        assertEquals(this.emailStr, emailStr);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForTwoSameEmail_thenReturnTrue() {
        Email newEmail2 = new Email("j.engels@helmo.be");

        boolean result = email.equals(newEmail2);
        boolean result2 = newEmail2.equals(email);

        assertTrue(result);
        assertTrue(result2);
    }

    @Test
    void givenStringFormatRight_whenCallEqualsForSameEmail_thenReturntrue() {
        boolean result = email.equals(email);

        assertTrue(result);
    }

    @Test
    void givenTwoDifferentEmail_whenCallEquals_thenReturnFalse(){
        Email newEmail2 = new Email("j.dupont@helmo.be");

        boolean result = email.equals(newEmail2);

        assertFalse(result);
    }

    @Test
    void givenRighEmail_whenCallEqualsWithNull_thenReturnFalse(){
        boolean result = email.equals(null);

        assertFalse(result);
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
    void giventRightEmail_whenCallHashCode_thenReturnHashCode() {
        Email newEmail = new Email(this.emailStr);
        int result = newEmail.hashCode();

        int value = email.hashCode();

        assertEquals(result, value);
    }
}
