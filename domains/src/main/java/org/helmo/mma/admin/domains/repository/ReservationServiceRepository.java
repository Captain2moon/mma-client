package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;

import java.util.List;

public interface ReservationServiceRepository {
    int addReservationService(int idReservation, int idService) throws WriteFileException;

    List<Integer> getServices(int idReservation) throws ReadException;

}
