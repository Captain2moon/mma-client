package org.helmo.mma.admin.domains.exception;

/**
 * Represents a checked exception that occurs when writing to a file fails.
 *
 * <P>
 *     This exception is throw when an error occurs during file write operation,
 *     such as insufficient permissions, an invalid file path.
 *     The calling code is required to handle this exception explicitly.
 * </P>
 */
public class WriteFileException extends Exception {
    /**
     * Constructs a new {@code WriteFileException} with the specified detail message.
     *
     * @param message the detail message providing information about the cause of the exception.
     */
    public WriteFileException(String message) {
        super(message);
    }
}
