package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.Student;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.test.util.Database;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests CRUD operations for the Student entity.
 */
public class StudentDaoTest {

    GenericDao<Student> dao;
    GenericDao<User> userDao;

    long firstStudentId;
    long secondStudentId;

    /**
     * Resets the database and creates test students.
     */
    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleanDB.sql");

        dao = new GenericDao<>(Student.class);
        userDao = new GenericDao<>(User.class);

        User firstUser = userDao.getById(1L);
        User secondUser = userDao.getById(2L);

        Student firstStudent = new Student(firstUser, "Test Student One");
        firstStudent.setPhoneNumber("6085551234");
        firstStudent.setContactEmail("student1@example.com");

        Student secondStudent = new Student(secondUser, "Test Student Two");

        firstStudentId = dao.insert(firstStudent);
        secondStudentId = dao.insert(secondStudent);
    }

    /**
     * Tests retrieving a student by id and accessing the associated user.
     */
    @Test
    void getByIdSuccess() {
        Student student = dao.getById(firstStudentId);

        assertNotNull(student);
        assertEquals("Test Student One", student.getDisplayName());
        assertEquals("6085551234", student.getPhoneNumber());
        assertEquals("student1@example.com", student.getContactEmail());

        assertNotNull(student.getUser());
        assertEquals("test-cognito-sub-1",
                student.getUser().getCognitoSub());
    }

    /**
     * Tests updating a student.
     */
    @Test
    void update() {
        Student student = dao.getById(firstStudentId);

        student.setDisplayName("Updated Student");
        student.setPhoneNumber("6085559999");

        dao.update(student);

        Student updatedStudent = dao.getById(firstStudentId);

        assertEquals("Updated Student", updatedStudent.getDisplayName());
        assertEquals("6085559999", updatedStudent.getPhoneNumber());
    }

    /**
     * Tests inserting a new student.
     */
    @Test
    void insert() {
        User user = userDao.getById(3L);

        Student student = new Student(user, "New Student");

        long insertedId = dao.insert(student);

        assertTrue(insertedId > 0);

        Student insertedStudent = dao.getById(insertedId);

        assertNotNull(insertedStudent);
        assertEquals("New Student", insertedStudent.getDisplayName());
        assertEquals(user.getId(), insertedStudent.getUser().getId());
    }

    /**
     * Tests deleting a student without deleting the associated user.
     */
    @Test
    void delete() {
        Student student = dao.getById(secondStudentId);

        dao.delete(student);

        assertNull(dao.getById(secondStudentId));
        assertNotNull(userDao.getById(2L));
    }

    /**
     * Tests retrieving all students.
     */
    @Test
    void getAll() {
        List<Student> students = dao.getAll();

        assertEquals(2, students.size());
    }
}
