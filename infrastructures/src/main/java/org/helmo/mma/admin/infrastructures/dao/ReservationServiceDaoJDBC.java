package org.helmo.mma.admin.infrastructures.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.repository.ReservationServiceRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReservationServiceDaoJDBC implements ReservationServiceRepository {
    private final Connection connection;
    private static final Logger LOGGER = LogManager.getLogger();

    public ReservationServiceDaoJDBC(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int addReservationService(int idReservation, int idService) throws WriteFileException {
        String query = "INSERT INTO Reservation_Service (id_Reservation, id_Service) VALUES (?, ?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)){
            preparedStatement.setInt(1, idReservation);
            preparedStatement.setInt(2, idService);

            return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
            throw new WriteFileException("Une erreur lors de l'écriture dans la table  \"Reservation_Service\" est survenu");
        }
    }

    @Override
    public List<Integer> getServices(int idReservation) throws ReadException {
        List<Integer> services = new ArrayList<>();
        String query = "SELECT * FROM Reservation_Service WHERE id_Reservation = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, idReservation);

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while (resultSet.next()) {
                    services.add(resultSet.getInt("id_Service"));
                }
            }
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
            throw new ReadException("Une erreur lors de la lecture du la table  \"ReservationService\" est survenu", e);
        }

        return services;
    }
}
