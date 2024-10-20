package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.ReadFileException;

import java.util.Set;

public interface CalandarRepository {
    Set<Event> readRepository() throws ReadFileException;
}
