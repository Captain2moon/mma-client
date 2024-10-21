package org.helmo.mma.admin.domains.service;

import java.time.LocalTime;
import java.util.List;

/**
 * Interface qui crée et retourne des slots de 30 minutes entre deux dates
 *
 * @author Jason Engels
 * @version 1.0
 */
public interface DaySlots {
    /**
     * Créate une collection de slot de 30 minutes
     *
     * @param start l'heure de départ
     * @param end l'heure de fin
     */
    void createSlots(LocalTime start, LocalTime end);

    /**
     * Retourne la collection de slot
     *
     * @return un liste de slot de 30 minutes
     */
    List<LocalTime> getSlots();
}
