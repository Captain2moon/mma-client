package org.helmo.mma.admin.infrastructures.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.UserRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;

/**
 * Implementation of the UserDao interface using JDBC for data access.
 * This class provides methods to interact with the "Utilisateur" table int a relational database.
 */
public class UserDaoJDBC implements UserRepository {
    private final Connection connection;
    private static final Logger LOOGER = LogManager.getLogger();

    /**
     * Constructs a UserDaoJDBC instance with the specified database connection.
     *
     * @param connection the database connection to be used by this DAO
     */
    public UserDaoJDBC(Connection connection) {
        this.connection = connection;
    }


    @Override
    public Set<User> read() throws ReadException {
        String query = "SELECT * FROM Utilisateur";
        Set<User> users = new HashSet<>();

        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                users.add(new User(
                        new Matricule(resultSet.getString("Id_User")),
                        new Email(resultSet.getString("Email")),
                        resultSet.getString("FullName")
                ));
            }
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException("Une erreur lors de la lecture du la table \"Utilisateur\" est survenu", e);
        }

        return users;
    }

    @Override
    public boolean existsUser(Matricule matricule) throws ReadException {
        String query = "SELECT * FROM Utilisateur WHERE Id_User = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, matricule.getUserMatricule());
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException("Une erreur lors de la lecture du la table  \"User\" est survenu", e);
        }


    }
}
