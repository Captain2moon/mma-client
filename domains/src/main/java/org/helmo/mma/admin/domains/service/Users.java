package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Interface représentant tout les utilisateurs, elle donne des méthode qui permet de récuper
 * des utilisateurs selon le matricule
 */
public interface Users {

    /**
     * Retourne tout les clés du map pour pouvoir les parcourirs
     *
     * @return un iterator de matricule représent les clés de la map
     */
    Iterator<Matricule> getKeys();

    /**
     * Retourn l'utilisateur lié au matricule
     *
     * @param matricule le matricule de l'utilisateur
     * @return un utilisateur
     */
    User getUser(Matricule matricule);

    /**
     * Vérifie si le matricule existe
     *
     * @param matricule matricule de l'utilisateur
     * @return true si le matricule existe
     */
    boolean isKey (String matricule);

    /**
     * Retourne un liste de donnée de l'utilisateur (nom et email)
     *
     * @param matricule le matricule de l'utilisateur
     * @return un tableau de string composé du nom et email
     */
    List<String> dataUser(Matricule matricule);

    Map<Matricule, User> getUsers(Set<Matricule> matricules);
}
