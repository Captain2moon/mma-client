package org.helmo.mma.admin.infrastructures.storage;

import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.repository.StorageInterface;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * The {@code SqlDataStorage} class provides an implementation of the {@link StorageInterface}
 * for managing SQL-based data storage systems. It handles transactional operations and
 * provides access to DAO objects for database operations.
 */
public class SqlDataStorage implements StorageInterface {
    private final Connection connection;

    /**
     * Constructs a new {@code SqlDataStorage} instance with the given SQL connection.
     * Initializes the {@link UserDao} for managing user-related database operations.
     *
     * @param connection The SQL {@link Connection} to be used for database operations.
     */
    public SqlDataStorage(Connection connection) {
        this.connection = connection;
    }


    @Override
    public void beginTransaction() throws DataBaseException {
        try {
            connection.setAutoCommit(false);
        } catch (SQLException e) {
            throw new DataBaseException("Un erreur est survenu durant la transaction");
        }
    }

    @Override
    public void commitTransaction() throws DataBaseException {
        try {
            connection.commit();
            connection.setAutoCommit(true);
        } catch (SQLException e) {
            throw new DataBaseException("Un erreur est survenu durant la transaction");
        }
    }

    @Override
    public void rollbackTransaction() throws DataBaseException {
        try {
            connection.rollback();
            connection.setAutoCommit(true);
        } catch (SQLException e) {
            throw new DataBaseException("Un erreur est survenu durant la transaction");
        }
    }
}
