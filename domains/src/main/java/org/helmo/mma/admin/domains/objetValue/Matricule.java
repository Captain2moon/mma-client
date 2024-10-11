package org.helmo.mma.admin.domains.objetValue;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Objects;
import java.util.regex.Pattern;

public final class Matricule {
    private static final String PATTERN_MATRICULE = "^[A-Za-z]\\d{6}$";
    private static final Logger LOGGER = LogManager.getLogger(Matricule.class);
    private final String matricule;

    public Matricule(String matricule) throws MatriculeFormatException {
        try {
            boolean canCreateMatricule = isRightFormat(matricule);
            if (canCreateMatricule) {
                this.matricule = matricule;
            }
        }
    }

    private boolean isRightFormat(String matricule) {
        if (!(matricule == null || matricule.isEmpty()) ) {
            return Pattern.matches(PATTERN_MATRICULE, matricule);
        } else {
            throw new MatriculeFormatException("Le format du matricule %s est incorrect !");
        }
    }

    public String getMatricule() {
        return matricule;
    }
g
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
}
