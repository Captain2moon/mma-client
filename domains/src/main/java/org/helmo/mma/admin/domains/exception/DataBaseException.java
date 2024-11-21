package org.helmo.mma.admin.domains.exception;

/**
 * Represents a checked exception that occurs during database operation
 *<p>
 *     This exception is throw when a specific issue related to database access
 *     or manipulation arises, requiring explicit handling by calling code
 *</p>
 */
public class DataBaseException extends Exception {
    /**
     * Constructs a new {@code DataBaseException} with the specified detail message.
     *
     * @param message the detail message providing more information about the cause of the exception
     */
    public DataBaseException(String message) {
        super(message);
    }
}
