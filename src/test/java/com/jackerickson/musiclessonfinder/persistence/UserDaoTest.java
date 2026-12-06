package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.test.util.Database;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests CRUD operations for the User entity.
 */
public class UserDaoTest {

    GenericDao<User> dao;

    /**
     * Resets the test database and initializes GenericDao.
     */
    @BeforeEach
    void setUp() {
        Database database = Database.getInstance();
        database.runSQL("cleanDB.sql");
        dao = new GenericDao<>(User.class);
    }

    /**
     * Tests retrieving a user by id.
     */
    @Test
    void getByIdSuccess() {
        User user = dao.getById(1L);

        assertNotNull(user);
        assertEquals("test-cognito-sub-1", user.getCognitoSub());
    }

    /**
     * Tests updating a user.
     */
    @Test
    void update() {
        User user = dao.getById(1L);
        user.setCognitoSub("updated-cognito-sub");

        dao.update(user);

        User updatedUser = dao.getById(1L);
        assertEquals("updated-cognito-sub", updatedUser.getCognitoSub());
    }

    /**
     * Tests inserting a new user.
     */
    @Test
    void insert() {
        User user = new User("new-test-cognito-sub");

        long insertedId = dao.insert(user);

        assertNotEquals(0L, insertedId);

        User insertedUser = dao.getById(insertedId);

        assertNotNull(insertedUser);
        assertEquals("new-test-cognito-sub", insertedUser.getCognitoSub());
    }

    /**
     * Tests deleting a user.
     */
    @Test
    void delete() {
        User user = dao.getById(2L);

        dao.delete(user);

        assertNull(dao.getById(2L));
    }

    /**
     * Tests retrieving all users.
     */
    @Test
    void getAll() {
        List<User> users = dao.getAll();

        assertEquals(3, users.size());
    }
}
