package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.Teacher;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.test.util.Database;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests CRUD operations for the Teacher entity.
 */
public class TeacherDaoTest {
    GenericDao<Teacher> dao;
    GenericDao<User> userDao;

    long firstTeacherId;
    long secondTeacherId;

    /**
     * Resets the database and creates test teachers.
     */
    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleanDB.sql");

        dao = new GenericDao<>(Teacher.class);
        userDao = new GenericDao<>(User.class);

        User firstUser = userDao.getById(1L);
        User secondUser = userDao.getById(2L);

        Teacher firstTeacher = new Teacher(firstUser, "Test Teacher One");
        firstTeacher.setAboutMe("I teach guitar lessons.");
        firstTeacher.setYearsExperience(5);
        firstTeacher.setZipCode("53703");
        firstTeacher.setCity("Madison");
        firstTeacher.setState("WI");
        firstTeacher.setLatitude(new BigDecimal("43.079575"));
        firstTeacher.setLongitude(new BigDecimal("-89.378389"));

        Teacher secondTeacher = new Teacher(secondUser, "Test Teacher Two");

        firstTeacherId = dao.insert(firstTeacher);
        secondTeacherId = dao.insert(secondTeacher);
    }

    /**
     * Tests retrieving a teacher by id and accessing the associated user.
     */
    @Test
    void getByIdSuccess() {
        Teacher teacher = dao.getById(firstTeacherId);

        assertNotNull(teacher);
        assertEquals("Test Teacher One", teacher.getDisplayName());
        assertEquals("I teach guitar lessons.", teacher.getAboutMe());
        assertEquals(5, teacher.getYearsExperience().intValue());
        assertEquals("53703", teacher.getZipCode());
        assertEquals("Madison", teacher.getCity());
        assertEquals("WI", teacher.getState());

        assertEquals(new BigDecimal("43.079575"), teacher.getLatitude());
        assertEquals(new BigDecimal("-89.378389"), teacher.getLongitude());

        assertNotNull(teacher.getUser());
        assertEquals("test-cognito-sub-1",
                teacher.getUser().getCognitoSub());
    }

    /**
     * Tests updating a teacher.
     */
    @Test
    void update() {
        Teacher teacher = dao.getById(firstTeacherId);

        teacher.setDisplayName("Updated Teacher");
        teacher.setYearsExperience(10);

        dao.update(teacher);

        Teacher updatedTeacher = dao.getById(firstTeacherId);

        assertEquals("Updated Teacher", updatedTeacher.getDisplayName());
        assertEquals(10, updatedTeacher.getYearsExperience().intValue());
    }

    /**
     * Tests inserting a new teacher.
     */
    @Test
    void insert() {
        User user = userDao.getById(3L);

        Teacher teacher = new Teacher(user, "New Teacher");
        teacher.setZipCode("53704");

        long insertedId = dao.insert(teacher);

        assertTrue(insertedId > 0);

        Teacher insertedTeacher = dao.getById(insertedId);

        assertNotNull(insertedTeacher);
        assertEquals("New Teacher", insertedTeacher.getDisplayName());
        assertEquals("53704", insertedTeacher.getZipCode());
        assertEquals(user.getId(), insertedTeacher.getUser().getId());
    }

    /**
     * Tests deleting a teacher without deleting the associated user.
     */
    @Test
    void delete() {
        Teacher teacher = dao.getById(secondTeacherId);

        dao.delete(teacher);

        assertNull(dao.getById(secondTeacherId));
        assertNotNull(userDao.getById(2L));
    }

    /**
     * Tests retrieving all teachers.
     */
    @Test
    void getAll() {
        List<Teacher> teachers = dao.getAll();

        assertEquals(2, teachers.size());
    }
}
