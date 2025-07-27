package org.helmo.mma.admin.infrastructures.storage;

import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.repository.*;
import org.helmo.mma.admin.infrastructures.dao.*;


import java.sql.Connection;
import java.sql.SQLException;

/**
 * The {@code SqlDataStorageJDBC} class provides an implementation of the {@link org.helmo.mma.admin.domains.repository.SqlDataStorage}
 * for managing SQL-based data storage systems. It handles transactional operations and
 * provides access to DAO objects for database operations.
 */
public class SqlDataStorageJDBC implements SqlDataStorage {
    private final Connection connection;
    private final ReservationBD calendarRepository;
    private final ReservationServiceRepository reservationServiceRepository;
    private final ServiceRepository serviceRepository;
    private final UserRepository userRepository;

    private final RoomRepository roomRepository;

    /**
     * Constructs a new {@code SqlDataStorageJDBC} instance with the given SQL connection.
     * Initializes the {@link SqlDataStorageJDBC} for managing user-related database operations.
     *
     * @param connection The SQL {@link Connection} to be used for database operations.
     */
    public SqlDataStorageJDBC(Connection connection) {
        this.connection = connection;
        this.calendarRepository = new CalendarDaoJDBC(connection);
        this.reservationServiceRepository = new ReservationServiceDaoJDBC(connection);
        this.serviceRepository = new ServiceDaoJDBC(connection);
        this.roomRepository = new RoomDaoJDBC(connection);
        this.userRepository = new UserDaoJDBC(connection);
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
    @Override
    public ReservationBD getCalendarRepository() {
        return calendarRepository;
    }
    @Override

    public ReservationServiceRepository getReservationServiceRepository() {
        return reservationServiceRepository;
    }

    @Override
    public ServiceRepository getServiceRepository() {
        return serviceRepository;
    }

    @Override
    public RoomRepository getRoomRepository() { return roomRepository; }

    @Override
    public UserRepository getUserRepository() { return userRepository; }

}
