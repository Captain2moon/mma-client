package org.helmo.mma.admin.infrastructures.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.domains.repository.ReservationBD;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Implementation of the {@link CalendarRepository} interface using JDBC to interact with a database.
 * <p>
 * The {@code CalendarDaoJDBC} class manages access to reservation data in the database, enabling
 * the retrieval of events and their associated details.
 * </p>
 */
public class CalendarDaoJDBC implements ReservationBD {
    public static final String READ_DB_RESERVATION_ERROR = "Une erreur lors de la lecture du la table  \"Reservation\" est survenu";
    private final Connection connection;
    private static final Logger LOOGER = LogManager.getLogger();

    /**
     * Constructs a new {@code CalendarDaoJDBC} instance with the specified database connection.
     *
     * @param connection the {@link Connection} to the database.
     */
    public CalendarDaoJDBC(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Set<Event> read() throws ReadException {
        String query = "SELECT * FROM Reservation";
        Set<Event> events = new HashSet<>();
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                events.add(new Event(
                        new IdRoom(resultSet.getString("Id_Room")),
                        new Matricule(resultSet.getString("Id_User")),
                        resultSet.getTimestamp("_start").toLocalDateTime(),
                        resultSet.getTimestamp("_end").toLocalDateTime(),
                        resultSet.getString("Summary"),
                        resultSet.getString("Summary")

                ));
            }
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException(READ_DB_RESERVATION_ERROR, e);
        }

        return events;
    }

    @Override
    public void addEvent(Event event, String username, String email) throws WriteFileException {
        String query = "INSERT INTO Reservation (Id_Room, Id_User, _start, _end, title, summary) VALUES (?,?,?,?,?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, event.idRoom().getId());
            preparedStatement.setString(2, event.matricule().getUserMatricule());
            preparedStatement.setTimestamp(3, Timestamp.valueOf(event.start()));
            preparedStatement.setTimestamp(4, Timestamp.valueOf(event.end()));
            preparedStatement.setString(5, event.title());
            preparedStatement.setString(6, event.summary());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new WriteFileException("Une erreur lors de l'écriture dans la table  \"Reservation\" est survenu");
        }

    }

    @Override
    public int getID(String idRoom, LocalDateTime start, LocalDateTime end) throws ReadException {
        String query = "SELECT * FROM Reservation WHERE Id_Room = ? AND _start = ? AND _end = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            return getIdInReservationTable(idRoom, start, end, preparedStatement);
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException(READ_DB_RESERVATION_ERROR, e);
        }
    }

    @Override
    public int getID(String idRoom, LocalDateTime start) throws ReadException {
        String query = "SELECT * FROM Reservation WHERE Id_Room = ? AND ? >= _start \n AND ? <= _end;";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            return getIdInReservationTable(idRoom, start, start, preparedStatement);
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException(READ_DB_RESERVATION_ERROR, e);
        }
    }

    @Override
    public boolean overlaps(LocalDateTime start, LocalDateTime end) throws ReadException {
        String query = "SELECT * FROM Reservation WHERE _start < ? AND _end > ? LIMIT 1";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setTimestamp(1, Timestamp.valueOf(end));
            statement.setTimestamp(2, Timestamp.valueOf(start));

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException(READ_DB_RESERVATION_ERROR, e);
        }
    }
    private static int getIdInReservationTable(String idRoom, LocalDateTime firstTime, LocalDateTime secondTime, PreparedStatement preparedStatement) throws SQLException {
        preparedStatement.setString(1, idRoom);
        preparedStatement.setTimestamp(2, Timestamp.valueOf(firstTime));
        preparedStatement.setTimestamp(3, Timestamp.valueOf(secondTime));
        try (ResultSet resultSet = preparedStatement.executeQuery()) {
            if (resultSet.next()) {
                return resultSet.getInt("id_reservation");
            }
        }
        return -1;
    }
}
