package org.helmo.mma.admin.domains.objetValue;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.exception.EmailFormatException;
import org.helmo.mma.admin.domains.exception.MatriculeFormatException;

import java.util.Objects;

/**
 * Représent un email avec un format spécifique. L'email doit commencer par une ou plusieur lettre minuscule
 * suivie par un point, par une ou plusieur lettre minuscule, par un @ et finalement par helmo.be.
 * Cette classe assure la validation du format lors de la création d'un objet Email.
 *
 * @version 1.0
 * @author Jason Engels
 */
public final class Email {
    private static final String PATTERN_EMAIL = "^[a-z]+\\.[a-z]+@helmo\\.be$";
    private static final Logger LOGGER = LogManager.getLogger();

    private final String email;

    /**
     * Crée un Email selon un format
     *
     * @param email une chaine de caractaire représentant l'email
     * @throws EmailFormatException lance un exception si le format est incorrect
     */
    public Email(String email) throws EmailFormatException {
        if (isValidFormat(email)) {
            this.email = email;
        } else {
            LOGGER.error("Format incorrect pour l'email: " + email);
            throw new EmailFormatException("L'email '" + email + "' n'est pas au bon format.");
        }
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;

        return other instanceof Email that && Objects.equals(email, that.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(email);
    }

    private boolean isValidFormat(String email) {
        return !(email == null || email.isEmpty()) && email.matches(PATTERN_EMAIL);
    }

}
