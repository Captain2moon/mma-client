package org.helmo.mma.admin.infrastructure.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CsvUserRepositoryTest {
    String path;
    List<User> users = new ArrayList<>();

    @BeforeEach
    public void setUp() {
        path = "src/test/resources/UsersTest.csv";

        users.add(new User("Alice", "alice@example.com", 30));
        users.add(new User("Bob", "bob@example.com", 25));
        users.add(new User("Charlie", "charlie@example.com", 35));
    }

    @Test
    public void givenFileExists_whenCallReadFile_thenListOfUsers() throws IOException {
        Files.createFile(Path.of(path));

        List<User> csvUser = CsvUserRepository.ReadFile();

        assertEquals(users, csvUser);
    }


}
