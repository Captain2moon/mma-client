package org.helmo.mma.admin.infrastructures.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.repository.RoomRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;

/**
 * Implementation of the {@link RoomRepository} interface using JDBC to interact with a database.
 * <p>
 * The {@code RoomDaoJDBC} class manages access to room data in the database, enabling
 * the retrieval of room details.
 * </p>
 */
public class RoomDaoJDBC implements RoomRepository {
    private final Connection connection;
    private static final Logger LOOGER = LogManager.getLogger();

    /**
     * Constructs a new {@code RoomDaoJDBC} instance with the specified database connection.
     *
     * @param connection the {@link Connection} to the database.
     */
    public RoomDaoJDBC(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Set<Room> read() throws ReadException {
        String query = "SELECT * FROM Room";
        Set<Room> rooms = new HashSet<>();

        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                rooms.add(new Room(
                        new IdRoom(resultSet.getString("Id_Room")),
                        resultSet.getString("Name"),
                        resultSet.getInt("capacity")
                ));
            }
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException("Une erreur lors de la lecture du la table  \"Room\" est survenu", e);
        }

        return rooms;
    }

    @Override
    public boolean existsRoom(IdRoom idRoom) throws ReadException {
        String query = "SELECT * FROM Room WHERE Id_Room = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, idRoom.getId());
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException("Une erreur lors de la lecture du la table  \"Room\" est survenu", e);
        }
    }
}
