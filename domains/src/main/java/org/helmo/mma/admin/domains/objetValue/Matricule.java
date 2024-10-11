package org.helmo.mma.admin.domains.objetValue;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.exception.MatriculeFormatException;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Représent un matricule avec un format spécifique. Le matricule doit commencer par une lettre Majuscule et
 * suivie par six chiffres. Cette classe assure la validation du format lors de la création d'un objet Matricule
 *
 * @version 1.0
 * @author Jason Engels
 */
public final class Matricule {
    private static final String PATTERN_MATRICULE = "^[A-Z]\\d{6}$";
    private static final Logger LOGGER = LogManager.getLogger(Matricule.class);
    private final String matricule;

    /**
     * Crée un Matricule selon un format
     *
     * @param matricule une chaine de caractaire représentant le matricule
     * @throws MatriculeFormatException lance un exception si le format est incorrect
     */
    public Matricule(String matricule) throws MatriculeFormatException {
        if (isRightFormat(matricule)) {
            this.matricule = matricule;
        } else {
            LOGGER.error("Format incorrect pour le matricule: " + matricule);
            throw new MatriculeFormatException("Le matricule '" + matricule + "' n'est pas au bon format.");
        }
    }

    /**
     * Retourne le matricule en format string
     * @return le Matricule en format string
     */
    public String getMatricule() {
        return matricule;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;

        return other instanceof Matricule that
                && Objects.equals(this.matricule, that.matricule);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(matricule);
    }

    private boolean isRightFormat(String matricule) {
        if (!(matricule == null || matricule.isEmpty()) ) {
            LOGGER.info("format correct");
            return Pattern.matches(PATTERN_MATRICULE, matricule);
        }
        return false;
    }

}
