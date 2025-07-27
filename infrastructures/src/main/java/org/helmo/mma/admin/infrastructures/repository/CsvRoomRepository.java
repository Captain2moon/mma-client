package org.helmo.mma.admin.infrastructures.repository;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.FormatException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.repository.RoomRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Représent un dépôt pour la gestion des salles stockés dans un fichier CSV.
 * <p>
 *     Cette classe fournit des fonctionnalités pour lire les donnée des salles à partir d'un fichier CSV et les
 *     convertir en Objet {@link Room}.
 * </p>
 *
 * @author Jason Engels
 * @version 1.0.1
 */
public class CsvRoomRepository implements RoomRepository {
    private final Path path;

    /**
     * Crée une instance de {@link CsvRoomRepository} avec le chemin spécifié du fichier CSV
     *
     * @param path le chemin d'accés au fichier CSV contenant les donnée des rooms.
     *             ce paramétre ne doit pas être null et doit pointer vers un fichier valide.
     */
    public CsvRoomRepository(Path path) {
        this.path = Objects.requireNonNull(path);
    }


    /**
     * Lit le fichier CSV spécifié et retourne une liste des salles.
     *
     * <P>
     *     Cette méthode lit chaque ligne du fichier, extrait les informations concernant les salles (id,
     *     nom et capacité), et crée des objets {@link Room} correspondant
     * </P>
     *
     * @throws ReadException un exception lancé si une IOException est lancé
     * @return une liste de {@link User}  représentant les utilisateurs lus à partir du fichier CSV.
     */
    @Override
    public Set<Room> read() throws ReadException {
        Set<Room> roomsCsv = new HashSet<>();

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            createRoom(reader, roomsCsv);
        } catch (IOException | FormatException e) {
            throw new ReadException("Erreur dans la lecture de fichier ou le fichier n'existe pas", e.getCause());
        }

        return roomsCsv;
    }

    @Override
    public boolean existsRoom(IdRoom idRoom) throws ReadException {
        return false;
    }

    private void createRoom(BufferedReader reader, Set<Room> roomsCsv) throws IOException {
        String line;

        reader.readLine();

        line = reader.readLine();
        while (line != null && !line.isEmpty()) {
            IdRoom id = new IdRoom(line.split(";")[0]);
            String nom = line.split(";")[1];
            int capacity = Integer.parseInt(line.split(";")[2]);

            roomsCsv.add(new Room(id, nom, capacity));
            line = reader.readLine();
        }
    }


}
