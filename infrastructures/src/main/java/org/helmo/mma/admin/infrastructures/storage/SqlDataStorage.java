package org.helmo.mma.admin.infrastructures.storage;

import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.infrastructures.dao.UserDao;
import org.helmo.mma.admin.infrastructures.dao.UserDaoJDBC;

import java.sql.Connection;
import java.sql.SQLException;

public class SqlDataStorage implements StorageInterface {
    private final Connection connection;
    private final UserDao userDao;

    public SqlDataStorage(Connection connection) {
        this.connection = connection;
        this.userDao = new UserDaoJDBC(connection);
    }

    @Override
    public UserDao getUserDao() {
        return userDao;
    }

    @Override
    public void beginTransaction() {
        try {
            connection.setAutoCommit(false);
        } catch (SQLException e) {
            throw new DataBaseException("Un erreur est survenu durant la transaction");
        }
    }

    @Override
    public void commitTransaction() {
        try {
            connection.commit();
            connection.setAutoCommit(true);
        } catch (SQLException e) {
            throw new DataBaseException("Un erreur est survenu durant la transaction");
        }
    }

    @Override
    public void rollbackTransaction() {
        try {
            connection.rollback();
            connection.setAutoCommit(true);
        } catch (SQLException e) {
            throw new DataBaseException("Un erreur est survenu durant la transaction");
        }
    }
}
