package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Classe qui gérer tout les utilisateurs du systéme. Il contient un map avec comme clé le matricule
 * et commme valeur le utilisateur lié au matricule.
 * 
 * @author Jason Engels
 * @version 1.0
 */
public class AllUser implements Users {
    private final Map<Matricule, User> users;

    /**
     * Crée un Objet AllUser qui stock tout les utilisateurs du systéme
     * 
     * @param setUser Un set d'utilisateur
     */
    public AllUser(Set<User> setUser) {
        Objects.requireNonNull(setUser);

        users = setUser.stream()
                .collect(Collectors.toMap(
                        User::getMatricule,
                        user -> user
                ));
    }

    /**
     * Retourne le nombre d'utilisateur dans le systéme
     *
     * @return le nombre d'utilisateur
     */
    public int getUserCount() {
        return users.size();
    }

    @Override
    public boolean isKey (String matricule) {
        return users.containsKey(new Matricule(matricule));
    }

    @Override
    public Iterator<Matricule> getKeys() {
        return users.keySet().iterator();
    }

    @Override
    public User getUser(Matricule matricule) {
        return users.get(matricule);
    }
}
