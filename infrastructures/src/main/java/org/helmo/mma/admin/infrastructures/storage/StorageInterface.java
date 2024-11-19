package org.helmo.mma.admin.infrastructures.storage;

import org.helmo.mma.admin.infrastructures.dao.UserDao;

public interface StorageInterface {
    UserDao getUserDao();

    void beginTransaction();

    void commitTransaction();

    void rollbackTransaction();
}
