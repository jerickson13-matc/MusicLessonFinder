package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.Instrument;
import com.jackerickson.musiclessonfinder.entity.Lesson;
import com.jackerickson.musiclessonfinder.entity.Teacher;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.entity.Enrollment;
import com.jackerickson.musiclessonfinder.entity.SavedLesson;
import com.jackerickson.musiclessonfinder.test.util.Database;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests CRUD operations for the Lesson entity.
 */
public class LessonDaoTest {

    GenericDao<Lesson> dao;
    GenericDao<Teacher> teacherDao;
    GenericDao<User> userDao;
    GenericDao<Instrument> instrumentDao;

    long teacherId;
    long firstLessonId;
    long secondLessonId;

    /**
     * Resets the database and creates test lessons.
     */
    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleandb.sql");

        dao = new GenericDao<>(Lesson.class);
        teacherDao = new GenericDao<>(Teacher.class);
        instrumentDao = new GenericDao<>(Instrument.class);
    }

    /**
     * Tests retrieving a lesson by id and its relationships.
     */
    @Test
    void getByIdSuccess() {
        Lesson lesson = dao.getById(1L);

        assertNotNull(lesson);
        assertEquals("Beginner Guitar", lesson.getTitle());
        assertEquals("Introduction to guitar.", lesson.getDescription());
        assertEquals(new BigDecimal("45.00"), lesson.getPrice());
        assertEquals(LocalDateTime.of(2027, 1, 10, 14, 0), lesson.getStartDatetime());
        assertEquals(60, lesson.getDurationMinutes());
        assertEquals(1, lesson.getMaxStudents());
        assertTrue(lesson.isActive());

        assertNotNull(lesson.getTeacher());
        assertEquals("Test Teacher One", lesson.getTeacher().getDisplayName());

        assertNotNull(lesson.getInstrument());
        assertEquals("Guitar", lesson.getInstrument().getName());
    }

    /**
     * Tests updating a lesson.
     */
    @Test
    void update() {
        Lesson lesson = dao.getById(1L);

        lesson.setTitle("Intermediate Guitar");
        lesson.setPrice(new BigDecimal("60.00"));
        lesson.setActive(false);

        dao.update(lesson);

        Lesson updatedLesson = dao.getById(1L);

        assertEquals("Intermediate Guitar", updatedLesson.getTitle());
        assertEquals(new BigDecimal("60.00"), updatedLesson.getPrice());
        assertFalse(updatedLesson.isActive());
    }

    /**
     * Tests inserting a new lesson.
     */
    @Test
    void insert() {
        Teacher teacher = teacherDao.getById(1L);
        Instrument drums = instrumentDao.getById(3L);

        Lesson lesson = new Lesson(
                teacher,
                drums,
                "Beginner Drums",
                new BigDecimal("40.00"),
                LocalDateTime.of(2027, 1, 12, 16, 0),
                30
        );

        long insertedId = dao.insert(lesson);

        assertTrue(insertedId > 0);

        Lesson insertedLesson = dao.getById(insertedId);

        assertNotNull(insertedLesson);
        assertEquals("Beginner Drums", insertedLesson.getTitle());
        assertEquals("Drums", insertedLesson.getInstrument().getName());
        assertEquals(1L, insertedLesson.getTeacher().getId().longValue());
    }

    /**
     * Tests deleting a lesson without deleting its teacher or instrument.
     */
    @Test
    void delete() {
        Lesson lesson = dao.getById(3L);

        dao.delete(lesson);

        assertNull(dao.getById(3L));
        assertNotNull(teacherDao.getById(2L));
        assertNotNull(instrumentDao.getById(1L));
    }

    /**
     * Tests retrieving all lessons.
     */
    @Test
    void getAll() {
        List<Lesson> lessons = dao.getAll();

        assertEquals(4, lessons.size());
    }

    /**
     * Tests that deleting a lesson deletes only its own enrollments and saved lessons.
     */
    @Test
    void deleteLessonDeletesEnrollmentsAndSavedLessons() {
        GenericDao<Enrollment> enrollmentDao = new GenericDao<>(Enrollment.class);
        GenericDao<SavedLesson> savedLessonDao = new GenericDao<>(SavedLesson.class);

        dao.delete(dao.getById(1L));

        assertNull(dao.getById(1L));
        assertNull(enrollmentDao.getById(1L));
        assertNull(savedLessonDao.getById(1L));

        // Lesson 2's enrollment and saved lesson are not affected
        assertNotNull(enrollmentDao.getById(2L));
        assertNotNull(savedLessonDao.getById(2L));

        assertNotNull(teacherDao.getById(1L));
    }
}
