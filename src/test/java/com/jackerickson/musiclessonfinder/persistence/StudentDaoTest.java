package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.Student;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.entity.Enrollment;
import com.jackerickson.musiclessonfinder.entity.Lesson;
import com.jackerickson.musiclessonfinder.entity.SavedLesson;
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

    /**
     * Resets the database and creates test students.
     */
    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleandb.sql");

        dao = new GenericDao<>(Student.class);
        userDao = new GenericDao<>(User.class);
    }

    /**
     * Tests retrieving a student by id and accessing the associated user.
     */
    @Test
    void getByIdSuccess() {
        Student student = dao.getById(1L);

        assertNotNull(student);
        assertEquals("Test Student One", student.getDisplayName());
        assertEquals("6085551234", student.getPhoneNumber());
        assertEquals("student1@example.com", student.getContactEmail());

        assertNotNull(student.getUser());
        assertEquals("test-cognito-sub-1", student.getUser().getCognitoSub());
    }

    /**
     * Tests updating a student.
     */
    @Test
    void update() {
        Student student = dao.getById(1L);

        student.setDisplayName("Updated Student");
        student.setPhoneNumber("6085559999");

        dao.update(student);

        Student updatedStudent = dao.getById(1L);

        assertEquals("Updated Student", updatedStudent.getDisplayName());
        assertEquals("6085559999", updatedStudent.getPhoneNumber());
    }

    /**
     * Tests inserting a new student.
     */
    @Test
    void insert() {
        User user = userDao.getById(6L);

        Student student = new Student(user, "New Student");

        long insertedId = dao.insert(student);

        assertTrue(insertedId > 0);

        Student insertedStudent = dao.getById(insertedId);

        assertNotNull(insertedStudent);
        assertEquals("New Student", insertedStudent.getDisplayName());
        assertEquals(6L, insertedStudent.getUser().getId().longValue());
    }

    /**
     * Tests deleting a student without deleting the associated user.
     */
    @Test
    void delete() {
        Student student = dao.getById(2L);

        dao.delete(student);

        assertNull(dao.getById(2L));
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

    /**
     * Tests that deleting a student deletes their enrollments and saved lessons,
     * but not the user or the lessons.
     */
    @Test
    void deleteStudentDeletesEnrollmentsAndSavedLessons() {
        GenericDao<Enrollment> enrollmentDao = new GenericDao<>(Enrollment.class);
        GenericDao<SavedLesson> savedLessonDao = new GenericDao<>(SavedLesson.class);
        GenericDao<Lesson> lessonDao = new GenericDao<>(Lesson.class);

        dao.delete(dao.getById(1L));

        assertNull(dao.getById(1L));
        assertNull(enrollmentDao.getById(1L));
        assertNull(enrollmentDao.getById(2L));
        assertNull(savedLessonDao.getById(1L));
        assertNull(savedLessonDao.getById(2L));

        assertNotNull(userDao.getById(1L));
        assertNotNull(lessonDao.getById(1L));
        assertNotNull(lessonDao.getById(2L));
    }
}
