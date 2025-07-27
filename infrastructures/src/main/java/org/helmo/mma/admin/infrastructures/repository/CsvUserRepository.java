package org.helmo.mma.admin.infrastructures.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.FormatException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.UserRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Représent un dépôt pour la gestion des utilisateurs stockés dans un fichier CSV.
 * <p>
 *     Cette classe fournit des fonctionnalités pour lire les donnée des utilisateur à partir d'un fichier CSV et les
 *     convertir en Objet {@link User}.
 * </p>
 *
 * @author Jason Engels
 * @version 1.0.1
 */
public class CsvUserRepository implements UserRepository {
    private final Path path;

    /**
     * Crée une instance de {@link CsvUserRepository} avec le chemin spécifié du fichier CSV
     *
     * @param path le chemin d'accés au fichier CSV contenant les donnée d'utilisateur.
     *             ce paramétre ne doit pas être null et doit pointer vers un fichier valide.
     */
    public CsvUserRepository(Path path) {
        this.path = Objects.requireNonNull(path);
    }

    /**
     * Lit le fichier CSV spécifié et retourne une liste d'utilisateurs.
     *
     * <P>
     *     Cette méthode lit chaque ligne du fichier, extrait les informations concernant les utilisateurs (matricule,
     *     email et nom complet), et crée des objets {@link User} correspondant
     * </P>
     *
     * @throws ReadException un exception lancé si une IOException est lancé
     * @return une liste de {@link User}  représentant les utilisateurs lus à partir du fichier CSV.
     */
    @Override
    public Set<User> read() throws ReadException {
        Set<User> usersCsv = new HashSet<>();

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            createUser(reader, usersCsv);
        } catch (IOException | FormatException e) {
            throw new ReadException("Erreur dans la lecture de fichier ou le fichier n'existe pas", e.getCause());
        }

        return usersCsv;
    }

    @Override
    public boolean existsUser(Matricule matricule) throws ReadException {
        return false;
    }

    private void createUser(BufferedReader reader, Set<User> usersCsv) throws IOException {
        String line;

        reader.readLine();

        line = reader.readLine();

        while (line != null && !line.isEmpty()) {
            Matricule matricule = new Matricule(line.split(";")[0]);
            Email email = new Email(line.split(";")[1]);
            String name = line.split(";")[2];
            usersCsv.add(new User(matricule, email, name));

            line = reader.readLine();
        }
    }
}
