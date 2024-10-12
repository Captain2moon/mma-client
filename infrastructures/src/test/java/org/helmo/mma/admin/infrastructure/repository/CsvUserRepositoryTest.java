package org.helmo.mma.admin.infrastructure.repository;

import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.EmailFormatException;
import org.helmo.mma.admin.domains.exception.MatriculeFormatException;
import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.infrastructures.repository.CsvUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CsvUserRepositoryTest {
    String path;
    List<User> users = new ArrayList<>();

    @BeforeEach
    public void setUp() throws MatriculeFormatException, EmailFormatException, IOException {
        path = "src/test/resources/UsersTest.csv";

        users.add(new User(new Matricule("Q123045"), new Email("a.durant@helmo.be"), "Alice Durant"));
        users.add(new User(new Matricule("Q123455"), new Email("b.martin@helmo.be"), "Bob Martin"));
        users.add(new User(new Matricule("A451584"), new Email("c.charlie@helmo.be"), "Charlie Charlie"));

        if (Files.notExists(Path.of(path))) {
            Files.createFile(Path.of(path));
        }
    }

    @Test
    public void givenFileExists_whenCallReadFile_thenListOfUsers() throws IOException, MatriculeFormatException, EmailFormatException {

        Files.write(Path.of(path),
                """
                Matricule;Email;Nom
                Q123045,a.durant@helmo.be,Alice Durant
                Q123455,b.martin@helmo.be,Bob Martin
                A451584,c.charlie@helmo.be,Charlie Charlie
                """.getBytes());
        CsvUserRepository repository = new CsvUserRepository(path);

        List<User> csvUser = repository.readFile();

        assertEquals(users, csvUser);
        assertEquals(3, csvUser.size());
    }

    @Test
    void givenFileExistsButEmpty_whenCallReadFile_thenListEmptyList() throws IOException, MatriculeFormatException, EmailFormatException {

        Files.write(Path.of(path), "Matricule;Email;Nom".getBytes());
        CsvUserRepository repository = new CsvUserRepository(path);

        List<User> csvUser = repository.readFile();

        assertEquals(0, csvUser.size());
    }

    @Test
    void givenNoFile_whenCallReadFile_thenIOException() throws IOException, MatriculeFormatException, EmailFormatException {
        CsvUserRepository repository = new CsvUserRepository("src/test/resources/Users.csv");

        assertThrows(IOException.class, () -> repository.readFile());
    }

    @Test
    void givenPathNull_whenCallReadFile_thenNullPointerException() throws IOException, MatriculeFormatException, EmailFormatException {
        assertThrows(NullPointerException.class, () -> new CsvUserRepository(null));
    }
}
