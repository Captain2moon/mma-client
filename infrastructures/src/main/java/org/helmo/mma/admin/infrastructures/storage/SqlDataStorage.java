package org.helmo.mma.admin.infrastructures.storage;

import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.infrastructures.dao.UserDao;
import org.helmo.mma.admin.infrastructures.dao.UserDaoJDBC;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * The {@code SqlDataStorage} class provides an implementation of the {@link StorageInterface}
 * for managing SQL-based data storage systems. It handles transactional operations and
 * provides access to DAO objects for database operations.
 */
public class SqlDataStorage implements StorageInterface {
    private final Connection connection;
    private final UserDao userDao;

    /**
     * Constructs a new {@code SqlDataStorage} instance with the given SQL connection.
     * Initializes the {@link UserDao} for managing user-related database operations.
     *
     * @param connection The SQL {@link Connection} to be used for database operations.
     */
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
