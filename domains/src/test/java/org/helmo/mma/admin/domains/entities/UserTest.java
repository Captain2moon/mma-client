package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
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
    void givenRightParameter_whenCallEqualsForDifferentUser_thenReturnFalse() {
        User user1 = new User(new Matricule("Q230182"), new Email("j.engels@helmo.be"), "User User");
        User user2 = new User(new Matricule("Q230182"), new Email("e.engels@helmo.be"), "User User");

        boolean result = user1.equals(user);
        boolean oppResult = user.equals(user1);
        boolean result2 = user1.equals(user2);

        assertFalse(result);
        assertFalse(oppResult);
        assertFalse(result2);
    }

    @Test
    void givenRightParameter_whenCallEqualsForDifferentObject_thenReturnFalse() {
        String userStr = "User(Matricule: M123456, Email: u.user@helmo.be, Nom: User)";

        boolean result = userStr.equals(user);

        assertFalse(result);
    }

    @Test
    void givenRighParameterAndNullObject_whenCallEqualsForRoomAndNull_thenReturnFalse() {
        boolean result = user.equals(null);

        assertFalse(result);
    }

    @Test
    void givenRightParameter_whenCallToString_thenReturnUserStringFormat() {
        String expected = "User(Matricule: M123456, Email: u.user@helmo.be, Nom: User User)";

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

    @Test
    void givenRightEmail_whenCallGetEmail_thenReturnStringEmail() {
        String emailStr = user.getEmail();

        verify(email).getUserEmail();
        assertEquals(emailStr, "u.user@helmo.be");
    }

    @Test
    void whenCallGetFullname_thenReturnUserFullname() {
        String fullname = "User User";

        String result = user.getFullName();

        assertEquals(fullname, result);
    }
}
