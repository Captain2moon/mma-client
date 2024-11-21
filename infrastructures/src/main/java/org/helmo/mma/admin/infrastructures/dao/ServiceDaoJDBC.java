package org.helmo.mma.admin.infrastructures.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.repository.ServiceRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Implementation of the {@link ServiceRepository} interface using JDBC to interact with a database.
 * <p>
 * The {@code ServiceDaoJDBC} class provides methods to access and manage service data in the database.
 * </p>
 */
public class ServiceDaoJDBC implements ServiceRepository {
    private final Connection connection;
    private final Logger LOOGER = LogManager.getLogger();

    /**
     * Constructs a new {@code ServiceDaoJDBC} instance with the specified database connection.
     *
     * @param connection the {@link Connection} to the database.
     */
    public ServiceDaoJDBC(Connection connection) {
        this.connection = connection;
    }
    @Override
    public int readByName(String name) throws ReadException {
       String query = "SELECT * FROM Service WHERE Label = ?";

       try (PreparedStatement statement = connection.prepareStatement(query)) {
           statement.setString(1, name);
           try (ResultSet resultSet = statement.executeQuery()) {
               if (resultSet.next()) {
                   return resultSet.getInt("Id_service");
               }
           }

       } catch (SQLException e) {
           LOOGER.error(e.getMessage());
           throw new ReadException("Une erreur lors de la lecture du la table  \"Service\" est survenu", e);
       }

       return -1;
    }
}
