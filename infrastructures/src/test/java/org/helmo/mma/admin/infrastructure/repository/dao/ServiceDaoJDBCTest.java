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
    private Connection connection;

    @BeforeEach
    public void setUp() throws Exception {
        this.connection = DriverManager.getConnection("jdbc:sqlite:src\\test\\resources\\dbTest.sqlite");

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

    @Test
    public void ShouldProjecteur_WhenIdIsThree() throws Exception {
        var id = 3;
        var service = "Projecteur";

        var result = serviceDao.getLabel(id);

        assertEquals(service, result);
    }

    @Test
    public void ShouldEmptyString_WhenIdIsOneHundred() throws Exception {
        var id = 100;
        var service = "";

        var result = serviceDao.getLabel(id);

        assertEquals(service, result);
    }

    @Test
    public void ShouldReturnId_whenLabelExists() throws Exception {
        var label = "Projecteur";
        var expectedID = 3;

        var result = serviceDao.getId(label);

        assertEquals(expectedID, result);
    }

    @Test
    public void ShouldReturnMinusOne_whenServicesDoesNotExist() throws Exception {
        var label = "Micro";
        var expectedID = -1;

        var result = serviceDao.getId(label);

        assertEquals(expectedID, result);
    }

    @Test
    public void ShouldReturnTrue_whenLabelExists() throws Exception {
        var label = "Projecteur";

        var result = serviceDao.existLabel(label);

        assertTrue(result);
    }

    @Test
    public void ShouldReturnFalse_whenLabelDoesNotExist() throws Exception {
        var label = "Micro";

        var result = serviceDao.existLabel(label);

        assertFalse(result);
    }

    @Test
    public void ShouldReadExeption_WhenCallReadAllAndConnectionIsClose () throws SQLException {
        connection.close();

        assertThrows(ReadException.class, () -> serviceDao.readAll());
    }

    @Test
    public void ShouldReadExeption_WhenCallIsIdExistAndConnectionIsClose() throws SQLException {
        connection.close();

        assertThrows(ReadException.class, () -> serviceDao.isIdExist(1));
    }

    @Test
    public void ShouldReadExeption_WhenCallGetLabelAndConnectionIsClose() throws SQLException {
        connection.close();

        assertThrows(ReadException.class, () -> serviceDao.getLabel(1));
    }

    @Test
    public void ShouldReadException_whenCallGetIdAndConnectionIsClose() throws SQLException {
        connection.close();

        assertThrows(ReadException.class, () -> serviceDao.getId("Projecteur"));
    }

    @Test
    public void ShouldReadException_whenCallExistLabelAndConnectionIsClose() throws SQLException {
        connection.close();

        assertThrows(ReadException.class, () -> serviceDao.existLabel("Projecteur"));
    }
}
