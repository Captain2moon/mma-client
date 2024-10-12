package org.helmo.mma.admin.infrastructure.repository;


import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.infrastructures.repository.CsvUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CsvRoomRepositoryTest {
    String path;
    List<Room> rooms = new ArrayList<>();

    @BeforeEach
    public void setUp() throws IOException {
        path = "src/test/resources/RoomsTest.csv";

        rooms.add(new Room(new IDRoom("LC1"), "Learning Center 1", 20));
        rooms.add(new Room(new IDRoom("LC2"), "Learning Center 2", 20));
        rooms.add(new Room(new IDRoom("LB1"), "Learning box 1", 5));

        if (Files.notExists(Path.of(path))) {
            Files.createFile(Path.of(path));
        }
    }

    @Test
    public void givenFileExists_whenCallReadFile_thenListOfRooms() throws IOException{

        Files.write(Path.of(path),
                """
                Identifiant;Nom;Capacité
                LC1;Learning Center 1;20
                LC2;Learning center 2;20
                LB1;Learning box 1;5
                """.getBytes());
        CsvUserRepository repository = new CsvUserRepository(path);

        List<User> csvUser = repository.readFile();

        assertEquals(users, csvUser);
        assertEquals(3, csvUser.size());
    }
}
