package org.helmo.mma.admin.infrastructure.repository.dao;


import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.UserRepository;
import org.helmo.mma.admin.infrastructures.dao.UserDaoJDBC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserDaoJDBCTest {
    private UserRepository userDao;

    @BeforeEach
    public void Setup() throws Exception {
        Connection connection = DriverManager.getConnection("jdbc:mysql://192.168.132.200:13306/Q230182", "Q230182", "0182");

        userDao = new UserDaoJDBC(connection);
    }

    @Test
    public void ShouldTenUser_WhenCallRead() throws Exception {
        Set<User> users;
        User user = new User(new Matricule("A123456"), new Email("j.dupont@helmo.be"), "Jean Dupont");

        users = userDao.read();

        assertEquals(10, users.size());
        assertTrue(users.contains(user));
    }
}
