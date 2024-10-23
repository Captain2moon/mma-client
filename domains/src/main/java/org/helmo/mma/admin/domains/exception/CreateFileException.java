package org.helmo.mma.admin.domains.exception;

/**
 * Exception lancé lors de la création du fichier
 */
public class CreateFileException extends Exception {
    /**
     * Crée une nouvelle exception de type createFileException
     *
     * @param message le message de l'exception
     * @param cause la cause de l'exception
     */
    public CreateFileException(String message, Throwable cause) {
        super(message, cause);
    }
}
