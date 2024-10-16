package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.exception.ReadFileException;

import java.util.Set;

/**
 *Interface représentant un dépôts pour gérer la lecture des objets de type {@link Room}.
 * Cette interface fournit un méthode de lecture.
 *
 * @version 1.0
 * @author Jason Engels
 */
public interface RoomRepository {
    /**
     * Lit les donnée et le retourne sous forme du set de {@link Room}
     *
     * @return un set de {@link Room}
     * @throws ReadFileException une exception lancé lors d'un {@link java.io.IOException}
     */
    Set<Room> readFile() throws ReadFileException;
}
