package org.helmo.mma.admin.infrastructure.repository.dao;

import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.repository.ServiceRepository;
import org.helmo.mma.admin.infrastructures.dao.ServiceDaoJDBC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ServiceDaoJDBCTest {
    private ServiceRepository serviceDao;

    @BeforeEach
    public void setUp() throws Exception {
        Connection connection = DriverManager.getConnection("jdbc:mysql://192.168.132.200:13306/Q230182", "Q230182", "0182");

        serviceDao = new ServiceDaoJDBC(connection);
    }

    @Test
    public void ShouldServicesNourriture_WhenCallRead() throws Exception {
        int id = serviceDao.readByName("Nourriture");

        assertEquals(2, id);
    }

    @Test
    public void ShouldNoServices_WhenCallReadNoExistName() throws Exception {
        int id = serviceDao.readByName("Fusée");

        assertEquals(-1, id);
    }

    @Test
    public void ShouldReadException_WhenCallReadWithBadConnection() throws SQLException {
        Connection connection = DriverManager.getConnection("jdbc:mysql://192.168.132.200:13306/Q230182", "Q230182", "0182");
        connection.close();
        ServiceRepository serviceDao = new ServiceDaoJDBC(connection);

        assertThrows(ReadException.class, () -> serviceDao.readByName("Nourriture"));
    }
}
