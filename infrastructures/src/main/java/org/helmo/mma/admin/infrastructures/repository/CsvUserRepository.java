package org.helmo.mma.admin.infrastructures.repository;

import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.EmailFormatException;
import org.helmo.mma.admin.domains.exception.MatriculeFormatException;
import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.UserRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Représent un dépôt pour la gestion des utilisateurs stockés dans un fichier CSV.
 * <p>
 *     Cette classe fournit des fonctionnalités pour lire les donnée des utilisateur à partir d'un fichier CSV et les
 *     convertir en Objet {@link User}.
 * </p>
 *
 * @author Jason Engels
 * @version 1.0
 */
public class CsvUserRepository implements UserRepository {
    private final String path;

    /**
     * Crée une instance de {@link CsvUserRepository} avec le chemin spécifié du fichier CSV
     *
     * @param path le chemin d'accés au fichier CSV contenant les donnée d'utilisateur.
     *             ce paramétre ne doit pas être null et doit pointer vers un fichier valide.
     */
    public CsvUserRepository(String path) {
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
     * @return une liste de {@link User}  représentant les utilisateurs lus à partir du fichier CSV.
     * @throws MatriculeFormatException Si le format du matricule est incorrect lors de la création d'un utilisateur
     * @throws EmailFormatException Si le format du email est incorrect lors de la création d'un utilisateur
     */
    @Override
    public List<User> readFile() throws IOException {
        List<User> usersCsv = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(Path.of(path))) {
            createUser(reader, usersCsv);
        }

        return usersCsv;
    }

    private void createUser(BufferedReader reader, List<User> usersCsv) throws IOException, MatriculeFormatException {
        String line;

        reader.readLine();

        line = reader.readLine();
        while (line != null) {
            Matricule matricule = new Matricule(line.split(",")[0]);
            Email email = new Email(line.split(",")[1]);
            String name = line.split(",")[2];

            usersCsv.add(new User(matricule, email, name));
            line = reader.readLine();
        }
    }
}
