package org.helmo.mma.admin.infrastructures.repository;

import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.repository.UserRepository;
import org.helmo.mma.admin.infrastructures.storage.SqlDataStorage;

import java.sql.SQLException;
import java.util.Set;

public class SqlUserRepository implements UserRepository {
    private final SqlDataStorage storage;

    public SqlUserRepository(SqlDataStorage storage) {
        this.storage = storage;
    }

    @Override
    public Set<User> readFile() throws ReadException {
        Set<User> users;
        try {
            storage.beginTransaction();

            users = storage.getUserDao().findAll();

            storage.commitTransaction();
        } catch (SQLException e) {
            storage.rollbackTransaction();
            throw new ReadException("Une erreur est survenu durant la transaction", e);
        }

        return users;
    }
}
