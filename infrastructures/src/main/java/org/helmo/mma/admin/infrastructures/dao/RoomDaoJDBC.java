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

public class RoomDaoJDBC implements RoomRepository {
    private final Connection connection;
    private final Logger LOOGER = LogManager.getLogger();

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
}
