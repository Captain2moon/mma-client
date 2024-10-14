package org.helmo.mma.admin.domains.objet_value;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.exception.IdFormatException;

import java.util.Objects;

public class IdRoom {
    private static final String PATTERN_MATRICULE = "^[A-Z]{2}\\d$";
    private static final Logger LOGGER = LogManager.getLogger();

    private String id;

    public IdRoom(String id) {
        if (isRightFormat(id)) {
            this.id = id;
        } else {
            LOGGER.error("IdRoom: " + id + " n'est pas valide");
            throw new IdFormatException("IdRoom: " + id + " n'est pas valide");
        }
    }

    private boolean isRightFormat(String id) {
        return !(id == null || id.isEmpty()) && id.matches(PATTERN_MATRICULE);
    }

    public String getId() {
        return id;
    }

    @Override
    public boolean equals(Object other) {
        return this == other || other instanceof IdRoom that && Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
