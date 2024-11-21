package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.exception.ReadException;

public interface ServiceRepository {
    int readByName(String name) throws ReadException;
}
