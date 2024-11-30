package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.exception.WriteFileException;

public interface ReservationServiceRepository {
    void addReservationService(int idReservation, int idService) throws WriteFileException;
}
