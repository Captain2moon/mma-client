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
    /**
     * Retrieves the ID of a service by its name.
     * <p>
     * This method looks up a service in the data source based on its label
     * and returns the corresponding service ID.
     * </p>
     *
     * @param name the name of the service to look up.
     * @return the ID of the service if found, otherwise -1.
     * @throws ReadException if an error occurs while reading from the data source.
     */
    int readByName(String name) throws ReadException;

    List<String> readAll() throws ReadException;
}
