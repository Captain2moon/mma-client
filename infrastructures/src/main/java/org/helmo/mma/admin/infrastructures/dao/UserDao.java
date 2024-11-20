package org.helmo.mma.admin.infrastructures.dao;

import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadException;

import java.sql.SQLException;
import java.util.Set;

/**
 * Data Access Object (DAO) interface for managing User entities.
 * Provider methods to interface with the data source to perform
 * operation related to user objects.
 *
 * @author Jason Engels
 * @version 1.0
 */
public interface UserDao {

     /**
     * Retrieves all User entities from the data source.
     *
     * @return a set containing all unique User objects.
     *
     * @throws ReadException if an error occurs while reading data from the database
     */
    Set<User> findAll() throws SQLException;
}
