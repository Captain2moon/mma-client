package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.util.Set;

/**
 * Interface représentant un dépôts pour gérer la lecture des objets de type {@link User}.
 * Cette interface fournit un méthode de lecture.
 *
 * @version 1.0
 * @author Jason Engels
 */
public interface UserRepository {
    /**
     * Lit les donnée et le retourne sous forme du set de {@link User}
     *
     * @return un set de {@link Room}
     * @throws ReadException une exception lancé lors d'un {@link java.io.IOException}
     */
    Set<User> read() throws ReadException;

    boolean existsUser(Matricule matricule) throws ReadException;
}
