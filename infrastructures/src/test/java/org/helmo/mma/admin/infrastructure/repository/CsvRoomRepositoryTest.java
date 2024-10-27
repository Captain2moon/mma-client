package org.helmo.mma.admin.infrastructure.repository;


import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.infrastructures.repository.CsvRoomRepository;
import org.helmo.mma.admin.infrastructures.repository.CsvUserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CsvRoomRepositoryTest {
    String path;
    Set<Room> rooms = new HashSet<>();

    @BeforeEach
    public void setUp() throws IOException {
        path = "src/test/resources/RoomsTest.csv";

        rooms.add(new Room(new IdRoom("LC1"), "Learning Center 1", 20));
        rooms.add(new Room(new IdRoom("LC2"), "Learning Center 2", 20));
        rooms.add(new Room(new IdRoom("LB1"), "Learning box 1", 5));

        if (Files.notExists(Path.of(path))) {
            Files.createFile(Path.of(path));
        }
    }

    @Test
    public void givenFileExists_whenCallReadFile_thenListOfRooms() throws ReadFileException, IOException {

        Files.write(Path.of(path),
                """
                Identifiant;Nom;Capacité
                LC1;Learning Center 1;20
                LC2;Learning center 2;20
                LB1;Learning box 1;5
                """.getBytes());
        CsvRoomRepository repository = new CsvRoomRepository(Path.of(path));

        Set<Room> csRooms = repository.readFile();

        assertEquals(rooms, csRooms);
        assertEquals(3, csRooms.size());
    }

    @Test
    public void givenIncorrect_whenCallReadFile_thenReturnReadFileException() throws IOException {
        CsvRoomRepository repository = new CsvRoomRepository(Path.of(path));
        String content = "RoomID;RoomName;Capacity\n" +
                "R1;Room A;invalidNumber\n";
        Files.writeString(Path.of(path), content);

        assertThrows(ReadFileException.class, repository::readFile,
                "Une ReadFileException devrait être levée en cas de FormatException dans createUser");
    }

    @Test
    public void givenEmptyFile_whenCallReadFile_thenNoReturnRoom() throws Exception {
        CsvRoomRepository repository = new CsvRoomRepository(Path.of(path));

       Set<Room> rooms = repository.readFile();

       assertEquals(0, rooms.size());
    }


    @Test
    void givenNullLigneAfterOneLine_whenCallReadFile_thenNoReturnOnRoom() throws Exception {
        Files.write(Path.of(path),
                """
                Identifiant;Nom;Capacité
                LC1;Learning Center 1;20

                LB1;Learning box 1;5
                """.getBytes());
        CsvRoomRepository repository = new CsvRoomRepository(Path.of(path));


        Set<Room> rooms = repository.readFile();

        assertEquals(1, rooms.size());
    }

    @AfterEach
    public void tearDown() throws IOException {
        Files.deleteIfExists(Path.of(path));
    }
}
