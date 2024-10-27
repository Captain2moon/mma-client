package org.helmo.mma.admin.domains.service;

import java.util.List;

/**
 * Interface qui gére les requet de recherche de réservation
 */
public interface RequestSearch {
    /**
     * Cherche une liste de 5 meilleur possible réservation.
     * 1) Plus une réservation est proche de la date meilleur c'est.
     * 2) Plus la durée entre le début et la fin est proche de la durée mentionné meilleur c'est
     * 3) Plus la capacité est proche de la capacité de la salle meilleur c'est
     *
     * @param dataSearch les donnée de recherche (la date, la durée et la capacité)
     * @return un liste de potentiel réservation composé de l'id, l'heure de débus et de fin
     */
    List<String[]> findAvailableRooms(String[] dataSearch);
}
