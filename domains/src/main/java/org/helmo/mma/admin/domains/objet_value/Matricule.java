package org.helmo.mma.admin.domains.objet_value;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.exception.MatriculeFormatException;

import java.util.Objects;

/**
 * Représent un matricule avec un format spécifique. Le matricule doit commencer par une lettre Majuscule et
 * suivie par six chiffres. Cette classe assure la validation du format lors de la création d'un objet Matricule
 *
 * @version 1.0
 * @author Jason Engels
 */
public final class Matricule {
    private static final String PATTERN_MATRICULE = "^[A-Z]\\d{6}$";
    private static final Logger LOGGER = LogManager.getLogger();

    private final String userMatricule;

    /**
     * Crée un Matricule selon un format
     *
     * @param matricule une chaine de caractaire représentant le matricule
     * @throws MatriculeFormatException lance un exception si le format est incorrect
     */
    public Matricule(String matricule) throws MatriculeFormatException {
        if (isRightFormat(matricule)) {
            this.userMatricule = matricule;
        } else {
            LOGGER.error("Format incorrect pour le matricule: " + matricule);
            throw new MatriculeFormatException("Le matricule '" + matricule + "' n'est pas au bon format.");
        }
    }

    /**
     * Retourne le matricule en format string
     * @return le Matricule en format string
     */
    public String getUserMatricule() {
        return userMatricule;
    }

    @Override
    public boolean equals(Object other) {
        return this == other || other instanceof Matricule that && Objects.equals(userMatricule, that.userMatricule);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(userMatricule);
    }

    private boolean isRightFormat(String matricule) {
        return !(matricule == null || matricule.isEmpty()) && matricule.matches(PATTERN_MATRICULE);
    }

}
