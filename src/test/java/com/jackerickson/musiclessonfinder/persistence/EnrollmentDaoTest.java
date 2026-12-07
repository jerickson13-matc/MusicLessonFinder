package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.*;
import com.jackerickson.musiclessonfinder.test.util.Database;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests CRUD operations for the Enrollment entity.
 */
public class EnrollmentDaoTest {

    GenericDao<Enrollment> dao;
    GenericDao<Student> studentDao;
    GenericDao<Lesson> lessonDao;

    long firstEnrollmentId;
    long secondEnrollmentId;
    long secondStudentId;
    long firstLessonId;

    /**
     * Resets the database and creates test enrollments.
     */
    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleanDB.sql");

        dao = new GenericDao<>(Enrollment.class);
        studentDao = new GenericDao<>(Student.class);
        lessonDao = new GenericDao<>(Lesson.class);

        GenericDao<User> userDao = new GenericDao<>(User.class);
        GenericDao<Teacher> teacherDao = new GenericDao<>(Teacher.class);
        GenericDao<Instrument> instrumentDao = new GenericDao<>(Instrument.class);

        Student firstStudent = new Student(
                userDao.getById(1L), "Test Student One"
        );

        Student secondStudent = new Student(
                userDao.getById(2L), "Test Student Two"
        );

        studentDao.insert(firstStudent);
        secondStudentId = studentDao.insert(secondStudent);

        Teacher teacher = new Teacher(
                userDao.getById(3L), "Test Teacher"
        );

        teacherDao.insert(teacher);

        Lesson firstLesson = new Lesson(
                teacher,
                instrumentDao.getById(1L),
                "Beginner Guitar",
                new BigDecimal("45.00"),
                LocalDateTime.of(2027, 1, 10, 14, 0),
                60
        );

        Lesson secondLesson = new Lesson(
                teacher,
                instrumentDao.getById(2L),
                "Beginner Piano",
                new BigDecimal("50.00"),
                LocalDateTime.of(2027, 1, 11, 15, 0),
                45
        );

        firstLessonId = lessonDao.insert(firstLesson);
        lessonDao.insert(secondLesson);

        Enrollment firstEnrollment =
                new Enrollment(firstStudent, firstLesson);

        Enrollment secondEnrollment =
                new Enrollment(firstStudent, secondLesson);

        firstEnrollmentId = dao.insert(firstEnrollment);
        secondEnrollmentId = dao.insert(secondEnrollment);
    }

    /**
     * Tests retrieving an enrollment and its relationships.
     */
    @Test
    void getByIdSuccess() {
        Enrollment enrollment = dao.getById(firstEnrollmentId);

        assertNotNull(enrollment);
        assertEquals("ENROLLED", enrollment.getStatus());
        assertNotNull(enrollment.getEnrolledAt());

        assertEquals("Test Student One",
                enrollment.getStudent().getDisplayName());

        assertEquals("Beginner Guitar",
                enrollment.getLesson().getTitle());
    }

    /**
     * Tests updating an enrollment.
     */
    @Test
    void update() {
        Enrollment enrollment = dao.getById(firstEnrollmentId);

        enrollment.setStatus("CANCELLED");

        dao.update(enrollment);

        Enrollment updatedEnrollment = dao.getById(firstEnrollmentId);

        assertEquals("CANCELLED", updatedEnrollment.getStatus());
    }

    /**
     * Tests inserting a new enrollment.
     */
    @Test
    void insert() {
        Student student = studentDao.getById(secondStudentId);
        Lesson lesson = lessonDao.getById(firstLessonId);

        Enrollment enrollment = new Enrollment(student, lesson);

        long insertedId = dao.insert(enrollment);

        assertTrue(insertedId > 0);

        Enrollment insertedEnrollment = dao.getById(insertedId);

        assertNotNull(insertedEnrollment);
        assertEquals("ENROLLED", insertedEnrollment.getStatus());

        assertEquals(secondStudentId,
                insertedEnrollment.getStudent().getId().longValue());

        assertEquals(firstLessonId,
                insertedEnrollment.getLesson().getId().longValue());
    }

    /**
     * Tests deleting an enrollment.
     */
    @Test
    void delete() {
        Enrollment enrollment = dao.getById(secondEnrollmentId);

        dao.delete(enrollment);

        assertNull(dao.getById(secondEnrollmentId));
    }

    /**
     * Tests retrieving all enrollments.
     */
    @Test
    void getAll() {
        List<Enrollment> enrollments = dao.getAll();

        assertEquals(2, enrollments.size());
    }
}
