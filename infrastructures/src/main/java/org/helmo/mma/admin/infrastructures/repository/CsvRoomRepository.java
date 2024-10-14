package org.helmo.mma.admin.infrastructures.repository;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CsvRoomRepository {
    private final String path;

    public CsvRoomRepository(String path) {
        this.path = Objects.requireNonNull(path);
    }

    public List<Room> readFile() throws IOException {
        List<Room> roomsCsv = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(Path.of(path))) {
            createUser(reader, roomsCsv);
        }

        return roomsCsv;
    }

    private void createUser(BufferedReader reader, List<Room> roomsCsv) throws IOException {
        String line;

        reader.readLine();

        line = reader.readLine();
        while (line != null) {
            IdRoom id = new IdRoom(line.split(";")[0]);
            String nom = line.split(";")[1];
            int capacity = Integer.parseInt(line.split(";")[2]);

            roomsCsv.add(new Room(id, nom, capacity));
            line = reader.readLine();
        }
    }


}
