package org.helmo.mma.admin.infrastructures.repository;

import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.MatriculeFormatException;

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

    public List<User> ReadFile() throws IOException, MatriculeFormatException {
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

        return usersCsv;
    }
}
