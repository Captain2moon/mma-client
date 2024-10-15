package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadFileException;

import java.io.IOException;
import java.util.List;

public interface UserRepository {
    List<User> readFile() throws ReadFileException;
}
