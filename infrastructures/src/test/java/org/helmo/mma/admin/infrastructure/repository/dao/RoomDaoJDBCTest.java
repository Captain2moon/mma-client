package org.helmo.mma.admin.infrastructure.repository.dao;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.repository.RoomRepository;
import org.helmo.mma.admin.infrastructures.dao.RoomDaoJDBC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RoomDaoJDBCTest {
    private RoomRepository roomDao;

    @BeforeEach
    public void setUp() throws Exception {
        Connection connection = DriverManager.getConnection("jdbc:mysql://192.168.132.200:13306/Q230182", "Q230182", "0182");

        roomDao = new RoomDaoJDBC(connection);
    }

    @Test
    public void ShouldFourRooms_WhenCallRead() throws Exception {
        Set<Room> rooms;
        Room room = new Room(new IdRoom("LC1"), "Learning Center 1", 20);

        rooms = roomDao.read();

        assertEquals(4, rooms.size());
        assertTrue(rooms.contains(room));
    }
}
