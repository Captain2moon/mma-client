package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdEvent;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.util.List;
import java.util.Map;

/**
 * Interface définissant le contrat pour l'exportation des événements vers un fichier.
 */
public interface ExportRepository {
    /**
     * Export une liste d'événements, associée à des utilisateurs et à des services, vers un fichier spécifié.
     *
     * @param events la liste des événements à exporter
     * @param users la map associant chaque matricule à son utilisateur
     * @param services la map associant chaque identifiant d'événement à une liste de service
     * @param path le chemin absolu du fichier de destination
     * @throws WriteFileException si une erreur survient lors de l'écriture du fichier
     */
    void export(List<Event> events, Map<Matricule, User> users, Map<IdEvent, List<String>> services, String path) throws WriteFileException;
}
