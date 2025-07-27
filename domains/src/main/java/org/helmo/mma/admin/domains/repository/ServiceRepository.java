package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.exception.ReadException;

import java.util.List;
import java.util.Set;

/**
 * Repository interface for accessing service data.
 * <p>
 * This interface defines the contract for reading service information from
 * a data source. Implementations should provide the logic for retrieving
 * services based on the given criteria.
 * </p>
 */
public interface ServiceRepository {
    List<String> readAll() throws ReadException;
    boolean isIdExist(int id) throws ReadException;

    String getLabel(int idService) throws ReadException;

    boolean existLabel(String label) throws ReadException;

    int getId(String label) throws ReadException;
}
