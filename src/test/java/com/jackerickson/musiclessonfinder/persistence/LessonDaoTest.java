package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.Instrument;
import com.jackerickson.musiclessonfinder.entity.Lesson;
import com.jackerickson.musiclessonfinder.entity.Teacher;
import com.jackerickson.musiclessonfinder.entity.User;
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
        Database.getInstance().runSQL("cleanDB.sql");

        dao = new GenericDao<>(Lesson.class);
        teacherDao = new GenericDao<>(Teacher.class);
        userDao = new GenericDao<>(User.class);
        instrumentDao = new GenericDao<>(Instrument.class);

        User user = userDao.getById(1L);

        Teacher teacher = new Teacher(user, "Test Teacher");
        teacherId = teacherDao.insert(teacher);

        Instrument guitar = instrumentDao.getById(1L);
        Instrument piano = instrumentDao.getById(2L);

        Lesson firstLesson = new Lesson(
                teacher,
                guitar,
                "Beginner Guitar",
                new BigDecimal("45.00"),
                LocalDateTime.of(2027, 1, 10, 14, 0),
                60
        );
        firstLesson.setDescription("Introduction to guitar.");

        Lesson secondLesson = new Lesson(
                teacher,
                piano,
                "Beginner Piano",
                new BigDecimal("50.00"),
                LocalDateTime.of(2027, 1, 11, 15, 0),
                45
        );

        firstLessonId = dao.insert(firstLesson);
        secondLessonId = dao.insert(secondLesson);
    }

    /**
     * Tests retrieving a lesson by id and its relationships.
     */
    @Test
    void getByIdSuccess() {
        Lesson lesson = dao.getById(firstLessonId);

        assertNotNull(lesson);
        assertEquals("Beginner Guitar", lesson.getTitle());
        assertEquals("Introduction to guitar.", lesson.getDescription());
        assertEquals(new BigDecimal("45.00"), lesson.getPrice());
        assertEquals(LocalDateTime.of(2027, 1, 10, 14, 0),
                lesson.getStartDatetime());
        assertEquals(60, lesson.getDurationMinutes());
        assertEquals(1, lesson.getMaxStudents());
        assertTrue(lesson.isActive());

        assertNotNull(lesson.getTeacher());
        assertEquals("Test Teacher",
                lesson.getTeacher().getDisplayName());

        assertNotNull(lesson.getInstrument());
        assertEquals("Guitar", lesson.getInstrument().getName());
    }

    /**
     * Tests updating a lesson.
     */
    @Test
    void update() {
        Lesson lesson = dao.getById(firstLessonId);

        lesson.setTitle("Intermediate Guitar");
        lesson.setPrice(new BigDecimal("60.00"));
        lesson.setActive(false);

        dao.update(lesson);

        Lesson updatedLesson = dao.getById(firstLessonId);

        assertEquals("Intermediate Guitar", updatedLesson.getTitle());
        assertEquals(new BigDecimal("60.00"), updatedLesson.getPrice());
        assertFalse(updatedLesson.isActive());
    }

    /**
     * Tests inserting a new lesson.
     */
    @Test
    void insert() {
        Teacher teacher = teacherDao.getById(teacherId);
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
        assertEquals(teacherId, insertedLesson.getTeacher().getId().longValue());
    }

    /**
     * Tests deleting a lesson without deleting its teacher or instrument.
     */
    @Test
    void delete() {
        Lesson lesson = dao.getById(secondLessonId);

        dao.delete(lesson);

        assertNull(dao.getById(secondLessonId));
        assertNotNull(teacherDao.getById(teacherId));
        assertNotNull(instrumentDao.getById(2L));
    }

    /**
     * Tests retrieving all lessons.
     */
    @Test
    void getAll() {
        List<Lesson> lessons = dao.getAll();

        assertEquals(2, lessons.size());
    }
}
