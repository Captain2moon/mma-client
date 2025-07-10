package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdEvent;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.util.List;
import java.util.Map;

public interface ExportRepository {
    void export(List<Event> events, Map<Matricule, User> users, Map<IdEvent, List<String>> services, String path) throws WriteFileException;
}
