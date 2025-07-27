package org.helmo.mma.admin.domains.exception;

/**
 *  Exception lancée lorsque un erreur de lecture est détecter lors de la lecture du fichier.
 *
 *  <p>
 *    Cette exception est une sous-classe de {@link Exception} et est
 *    utilisée pour signaler les erreur de lecture de fichier. Elle est crée lors d'une
 *    {@link java.io.IOException}
 *  </p>
 *  <p>
 *      Etant une {@link Exception} vérifiées, cette expression nécessite que
 *      l'appelant gère les erreurs appropriées en utilisant de bloc de code
 *      {@code try-catch}
 *  </p>
 *
 * @version 1.0
 * @author Jason Engels
 */
public class ReadException extends Exception {
    /**
     * Lance un exception de lecture
     *
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause est l'exception qui provoque cette exception
     */
    public ReadException(String message, Throwable cause) {
        super(message, cause);
    }

    public ReadException(String message) {
        super(message);
    }
}
