package org.helmo.mma.admin.infrastructure.repository.dao;

import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.repository.ServiceRepository;
import org.helmo.mma.admin.infrastructures.dao.ServiceDaoJDBC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

public class ServiceDaoJDBCTest {
    private ServiceRepository serviceDao;

    @BeforeEach
    public void setUp() throws Exception {
        Connection connection = DriverManager.getConnection("jdbc:sqlite:src\\test\\resources\\dbTest.sqlite");

        serviceDao = new ServiceDaoJDBC(connection);
    }

    @Test
    public void ShouldAllService_WhenCallReadAll() throws Exception {
        var service = serviceDao.readAll();

        assertEquals(4, service.size());
    }

    @Test
    public void ShouldExistIdService_WhenisIdExist() throws Exception {
        var result = serviceDao.isIdExist(2);

        assertTrue(result);
    }
}
