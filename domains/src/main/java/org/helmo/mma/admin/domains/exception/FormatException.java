package org.helmo.mma.admin.domains.exception;

/**
 *  Exception lancée lorsque le format d'un email est incorrect.
 *
 *  <p>
 *    Cette exception est une sous-classe de {@link Exception} et est
 *    utilisée pour signaler les erreurs de format qui se produisent lorsque
 *    un email ne respecte pas les critères de validation prévus. Elle
 *    peut être lancé durant la création d'un user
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
public class FormatException extends RuntimeException {
    /**
     * Lance un exception de format
     *
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public FormatException(String message) {
        super(message);
    }
}
