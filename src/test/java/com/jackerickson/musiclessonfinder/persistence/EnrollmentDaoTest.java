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
        Database.getInstance().runSQL("cleandb.sql");

        dao = new GenericDao<>(Enrollment.class);
        studentDao = new GenericDao<>(Student.class);
        lessonDao = new GenericDao<>(Lesson.class);
    }

    /**
     * Tests retrieving an enrollment and its relationships.
     */
    @Test
    void getByIdSuccess() {
        Enrollment enrollment = dao.getById(1L);

        assertNotNull(enrollment);
        assertEquals("ENROLLED", enrollment.getStatus());
        assertNotNull(enrollment.getEnrolledAt());

        assertEquals("Test Student One", enrollment.getStudent().getDisplayName());
        assertEquals("Beginner Guitar", enrollment.getLesson().getTitle());
    }

    /**
     * Tests updating an enrollment.
     */
    @Test
    void update() {
        Enrollment enrollment = dao.getById(1L);

        enrollment.setStatus("CANCELLED");

        dao.update(enrollment);

        Enrollment updatedEnrollment = dao.getById(1L);

        assertEquals("CANCELLED", updatedEnrollment.getStatus());
    }

    /**
     * Tests inserting a new enrollment.
     */
    @Test
    void insert() {
        Student student = studentDao.getById(2L);
        Lesson lesson = lessonDao.getById(1L);

        Enrollment enrollment = new Enrollment(student, lesson);

        long insertedId = dao.insert(enrollment);

        assertTrue(insertedId > 0);

        Enrollment insertedEnrollment = dao.getById(insertedId);

        assertNotNull(insertedEnrollment);
        assertEquals("ENROLLED", insertedEnrollment.getStatus());
        assertEquals(2L, insertedEnrollment.getStudent().getId().longValue());
        assertEquals(1L, insertedEnrollment.getLesson().getId().longValue());
    }

    /**
     * Tests deleting an enrollment.
     */
    @Test
    void delete() {
        Enrollment enrollment = dao.getById(2L);

        dao.delete(enrollment);

        assertNull(dao.getById(2L));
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
