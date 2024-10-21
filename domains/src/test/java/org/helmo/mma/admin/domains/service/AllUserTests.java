package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AllUserTests {
    Set<User> user;
    Set<Matricule> matricule;

    @BeforeEach
    public void setUp() {
        user = new HashSet<>(Arrays.asList(
                new User(new Matricule("Q230182"), new Email("j.engels@helmo.be"), "Jason Engels"),
                new User(new Matricule("Q450581"), new Email("j.dubon@helmo.be"), "Jason Dubon"),
                new User(new Matricule("G485446"), new Email("p.professeur@helmo.be"), "Professeur Professeur"),
                new User(new Matricule("P555255"), new Email("m.marc@helmo.be"), "Marc Marc")
        ));

        matricule = Set.of(
                new Matricule("Q230182"),
                new Matricule("Q450581"),
                new Matricule("G485446"),
                new Matricule("P555255")
        );
    }

    @Test
    void givenSetFourUser_whenCallGetKeys_thenReturnIteratorMatricule() {
        AllUser users = new AllUser(user);
        Iterator<Matricule> keys = users.getKeys();
        Set<Matricule> setKeys = new HashSet<>();
        keys.forEachRemaining(setKeys::add);

        boolean result = setKeys.equals(matricule);

        assertTrue(result);
    }

    @Test
    void givenSetFiveUser_whenCallGetUser_thenReturnUser() {
        AllUser users = new AllUser(user);
        Matricule matriculeUser = new Matricule("Q230182");
        User user1 = new User(
                new Matricule("Q230182"), new Email("j.engels@helmo.be"), "Jason Engels"
        );

        User result = users.getUser(matriculeUser);

        assertEquals(user1, result);
    }

    @Test
    void givenExistMatricul_whenCallIsKey_thenReturnTrue() {
        AllUser users = new AllUser(user);

        boolean result = users.isKey("Q230182");

        assertTrue(result);
    }
}
