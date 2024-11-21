package org.helmo.mma.admin.infrastructures.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.CalendarRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
public class CalendarDaoJDBC implements CalendarRepository {
    private final Connection connection;
    private final Logger LOOGER = LogManager.getLogger();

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
                        LocalDateTime.of(resultSet.getDate("dateReservation").toLocalDate(), resultSet.getTime("_start").toLocalTime()),
                        LocalDateTime.of(resultSet.getDate("dateReservation").toLocalDate(), resultSet.getTime("_end").toLocalTime()),
                        resultSet.getString("Summary"),
                        resultSet.getString("Summary")

                ));
            }
        } catch (SQLException e) {
            LOOGER.error(e.getMessage());
            throw new ReadException("Une erreur lors de la lecture du la table  \"Reservation\" est survenu", e);
        }

        return events;
    }

    @Override
    public void addEvent(Event event, String username, String email) {

    }
}
