package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.Teacher;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.entity.Instrument;
import com.jackerickson.musiclessonfinder.entity.Lesson;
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

    /**
     * Resets the database and creates test teachers.
     */
    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleandb.sql");

        dao = new GenericDao<>(Teacher.class);
        userDao = new GenericDao<>(User.class);
    }

    /**
     * Tests retrieving a teacher by id and accessing the associated user.
     */
    @Test
    void getByIdSuccess() {
        Teacher teacher = dao.getById(1L);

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
        assertEquals("test-cognito-sub-3", teacher.getUser().getCognitoSub());
    }

    /**
     * Tests updating a teacher.
     */
    @Test
    void update() {
        Teacher teacher = dao.getById(1L);

        teacher.setDisplayName("Updated Teacher");
        teacher.setYearsExperience(10);

        dao.update(teacher);

        Teacher updatedTeacher = dao.getById(1L);

        assertEquals("Updated Teacher", updatedTeacher.getDisplayName());
        assertEquals(10, updatedTeacher.getYearsExperience().intValue());
    }

    /**
     * Tests inserting a new teacher.
     */
    @Test
    void insert() {
        User user = userDao.getById(6L);

        Teacher teacher = new Teacher(user, "New Teacher");
        teacher.setZipCode("53704");

        long insertedId = dao.insert(teacher);

        assertTrue(insertedId > 0);

        Teacher insertedTeacher = dao.getById(insertedId);

        assertNotNull(insertedTeacher);
        assertEquals("New Teacher", insertedTeacher.getDisplayName());
        assertEquals("53704", insertedTeacher.getZipCode());
        assertEquals(6L, insertedTeacher.getUser().getId().longValue());
    }

    /**
     * Tests deleting a teacher without deleting the associated user.
     */
    @Test
    void delete() {
        Teacher teacher = dao.getById(3L);

        dao.delete(teacher);

        assertNull(dao.getById(3L));
        assertNotNull(userDao.getById(5L));
    }

    /**
     * Tests retrieving all teachers.
     */
    @Test
    void getAll() {
        List<Teacher> teachers = dao.getAll();

        assertEquals(3, teachers.size());
    }

    /**
     * Tests that deleting a teacher deletes their lessons,
     * but not the user or the instruments.
     */
    @Test
    void deleteTeacherDeletesLessons() {
        GenericDao<Lesson> lessonDao = new GenericDao<>(Lesson.class);
        GenericDao<Instrument> instrumentDao = new GenericDao<>(Instrument.class);

        dao.delete(dao.getById(1L));

        assertNull(dao.getById(1L));
        assertNull(lessonDao.getById(1L));
        assertNull(lessonDao.getById(2L));
        assertNull(lessonDao.getById(4L));

        assertNotNull(userDao.getById(3L));
        assertNotNull(instrumentDao.getById(1L));
        assertNotNull(instrumentDao.getById(2L));
    }
}
