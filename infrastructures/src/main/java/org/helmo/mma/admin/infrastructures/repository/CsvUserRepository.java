package org.helmo.mma.admin.infrastructures.repository;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvUserRepository {
    private String path;

    public CsvUserRepository(String path) {
        this.path = path;
    }

    public List<User> ReadFile() throws IOException {
        List<User> usersCsv = new ArrayList<>();
        String matricule, email, name;

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {
                matricule = line.split(",")[0];
                email = line.split(",")[1];
                name = line.split(",")[2];

                usersCsv.add(new User(matricule, email, name));
            }
        }
g
        return usersCsv;
    }
}
