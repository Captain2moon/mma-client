package org.helmo.mma.admin.infrastructures.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.repository.ServiceRepository;

import javax.lang.model.element.Name;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implementation of the {@link ServiceRepository} interface using JDBC to interact with a database.
 * <p>
 * The {@code ServiceDaoJDBC} class provides methods to access and manage service data in the database.
 * </p>
 */
public class ServiceDaoJDBC implements ServiceRepository {
    private final Connection connection;
    private static final Logger LOOGER = LogManager.getLogger();

    /**
     * Constructs a new {@code ServiceDaoJDBC} instance with the specified database connection.
     *
     * @param connection the {@link Connection} to the database.
     */
    public ServiceDaoJDBC(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<String> readAll() throws ReadException {
        String query = "SELECT * FROM Service ORDER BY id_service ASC";
        List<String> result = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                result.add(resultSet.getString("Label"));
            }

        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException("Une erreur lors de la lecture du la table  \"Service\" est survenu", e);
        }

        return result;
    }

    @Override
    public boolean isIdExist(int id) throws ReadException {
        String query = "SELECT * FROM Service WHERE id_service = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException("Une erreur lors de la lecture du la table  \"Service\" est survenu", e);
        }
    }

    @Override
    public String getLabel(int idService) throws ReadException {
        String query = "SELECT * FROM Service WHERE id_service = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, idService);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getString("Label");
                }
            }
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException("Une erreur lors de la lecture du la table  \"Service\" est survenu", e);
        }

        return "";
    }
}
