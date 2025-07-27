package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.ReadException;

import java.util.List;
import java.util.Map;

public interface ImportRepository {
    Map<Event, List<String>> importEvents(String pathString) throws ReadException;
}
