package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

public class UserTest {
    @Mock
    private Matricule matricule;
    @Mock
    private Email email;

    private User user;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        when(matricule.getUserMatricule()).thenReturn("M123456");
        when(email.getUserEmail()).thenReturn("u.user@helmo.be");

        user = new User(matricule, email, "User User");
    }

    @Test
    void givenRightParameter_whenCallEqualsForSameUser_thenReturnTrue() {
        User user1 = new User(matricule, email, "User User");

        boolean result = user1.equals(user1);

        assertTrue(result);
    }

    @Test
    void givenRightParameter_whenCallEqualsForTwoSameUser_thenReturnTrue() {
        User user1 = new User(matricule, email, "User User");
        User user2 = new User(matricule, email, "User User");

        boolean result = user1.equals(user2);
        boolean oppResult = user2.equals(user1);

        assertTrue(result);
        assertTrue(oppResult);

    }

    @Test
    void givenRightParameter_whenCallToString_thenReturnUserStringFormat() {
        String expected = "User(Matricule: M123456, Email: u.user@helmo.be, Nom: User User";

        String result = user.toString();

        assertEquals(expected, result);
    }

    @Test
    void givenRightParameter_whenCallHashCode_thenReturnUserHashCode() {
        User user1 = new User(matricule, email, "User User");
        int hashCodeExpected = user1.hashCode();

        int hashCode = user.hashCode();

        assertEquals(hashCodeExpected, hashCode);
    }
}
