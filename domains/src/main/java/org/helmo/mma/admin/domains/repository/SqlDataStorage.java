package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.exception.DataBaseException;

/**
 * The {@code SqlDataStorage} defines the methods for interacting with storage systems
 * to manage data access and transactional operations. Implementations of this interface
 * are expected to provider mechanism for accessing DOA objects and controlling transactions.
 *
 * @author Jason Engels
 */
public interface SqlDataStorage {
    /**
     * Initiates a new transaction in the storage system.
     * This method should be called before executing a series of operations
     * that need to be executed as a single unit of work.
     */
    void beginTransaction() throws DataBaseException;

    /**
     * Commits the current transaction, saving all changes made during the transaction
     * to the storage system. This method should be called after successfully executing
     * all operations within the transaction.
     */
    void commitTransaction() throws DataBaseException;

    /**
     * Rolls back the current transaction, undoing all changes made during the transaction.
     * This method should be called if an error occurs or if the operations within the
     * transaction cannot be completed successfully.
     */
    void rollbackTransaction() throws DataBaseException;

    ReservationBD getCalendarRepository();
    ReservationServiceRepository getReservationServiceRepository();
    ServiceRepository getServiceRepository();

    RoomRepository getRoomRepository();

    UserRepository getUserRepository();
}
