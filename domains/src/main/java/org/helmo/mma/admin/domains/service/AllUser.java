package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.util.*;
import java.util.stream.Collectors;

public class AllUser {
        private final Map<Matricule, User> users;

    public AllUser(Set<User> listUsers) {
        Objects.requireNonNull(listUsers);
        users = new HashMap<>();

        users = listUsers.stream()
                .collect(Collectors.toMap(
                        User::getMatricule,
                        user -> user
                ));
    }

    public Iterator<Matricule> getKeys() {
        return users.keySet().iterator();
    }

    public User getUser(Matricule matricule) {
        return users.get(matricule);
    }
}
