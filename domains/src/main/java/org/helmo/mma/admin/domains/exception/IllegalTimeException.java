package org.helmo.mma.admin.domains.exception;

/**
 * Exception lancé si un erreur dans les heure est trouvé.
 *
 */
public class IllegalTimeException extends RuntimeException {
    /**
     * Crée un exeption de type IllegalTimeException
     *
     * @param message le message de l'exception
     */
    public IllegalTimeException(String message) {
        super(message);
    }
}
