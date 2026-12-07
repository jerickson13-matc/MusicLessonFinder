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
 * Tests CRUD operations for the SavedLesson entity.
 */
public class SavedLessonDaoTest {

    GenericDao<SavedLesson> dao;
    GenericDao<Student> studentDao;
    GenericDao<Lesson> lessonDao;

    long firstSavedLessonId;
    long secondSavedLessonId;
    long secondStudentId;
    long firstLessonId;
    long secondLessonId;

    /**
     * Resets the database and creates test saved lessons.
     */
    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleanDB.sql");

        dao = new GenericDao<>(SavedLesson.class);
        studentDao = new GenericDao<>(Student.class);
        lessonDao = new GenericDao<>(Lesson.class);

        GenericDao<User> userDao = new GenericDao<>(User.class);
        GenericDao<Teacher> teacherDao = new GenericDao<>(Teacher.class);
        GenericDao<Instrument> instrumentDao = new GenericDao<>(Instrument.class);

        Student firstStudent = new Student(
                userDao.getById(1L),
                "Test Student One"
        );

        Student secondStudent = new Student(
                userDao.getById(2L),
                "Test Student Two"
        );

        studentDao.insert(firstStudent);
        secondStudentId = studentDao.insert(secondStudent);

        Teacher teacher = new Teacher(
                userDao.getById(3L),
                "Test Teacher"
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
        secondLessonId = lessonDao.insert(secondLesson);

        SavedLesson firstSavedLesson =
                new SavedLesson(firstStudent, firstLesson);

        SavedLesson secondSavedLesson =
                new SavedLesson(firstStudent, secondLesson);

        firstSavedLessonId = dao.insert(firstSavedLesson);
        secondSavedLessonId = dao.insert(secondSavedLesson);
    }

    /**
     * Tests retrieving a saved lesson and its relationships.
     */
    @Test
    void getByIdSuccess() {
        SavedLesson savedLesson = dao.getById(firstSavedLessonId);

        assertNotNull(savedLesson);

        assertEquals("Test Student One",
                savedLesson.getStudent().getDisplayName());

        assertEquals("Beginner Guitar",
                savedLesson.getLesson().getTitle());

        assertEquals(firstLessonId,
                savedLesson.getLesson().getId().longValue());
    }

    /**
     * Tests updating a saved lesson.
     */
    @Test
    void update() {
        SavedLesson savedLesson = dao.getById(firstSavedLessonId);

        Student secondStudent = studentDao.getById(secondStudentId);

        savedLesson.setStudent(secondStudent);

        dao.update(savedLesson);

        SavedLesson updatedSavedLesson =
                dao.getById(firstSavedLessonId);

        assertEquals(secondStudentId,
                updatedSavedLesson.getStudent().getId().longValue());

        assertEquals(firstLessonId,
                updatedSavedLesson.getLesson().getId().longValue());
    }

    /**
     * Tests inserting a new saved lesson.
     */
    @Test
    void insert() {
        Student student = studentDao.getById(secondStudentId);
        Lesson lesson = lessonDao.getById(secondLessonId);

        SavedLesson savedLesson = new SavedLesson(student, lesson);

        long insertedId = dao.insert(savedLesson);

        assertTrue(insertedId > 0);

        SavedLesson insertedSavedLesson = dao.getById(insertedId);

        assertNotNull(insertedSavedLesson);

        assertEquals(secondStudentId,
                insertedSavedLesson.getStudent().getId().longValue());

        assertEquals(secondLessonId,
                insertedSavedLesson.getLesson().getId().longValue());
    }

    /**
     * Tests deleting a saved lesson.
     */
    @Test
    void delete() {
        SavedLesson savedLesson = dao.getById(secondSavedLessonId);

        dao.delete(savedLesson);

        assertNull(dao.getById(secondSavedLessonId));

        // Deleting a saved lesson should not delete
        // the associated lesson or student.
        assertNotNull(lessonDao.getById(secondLessonId));
        assertNotNull(studentDao.getById(secondStudentId));
    }

    /**
     * Tests retrieving all saved lessons.
     */
    @Test
    void getAll() {
        List<SavedLesson> savedLessons = dao.getAll();

        assertEquals(2, savedLessons.size());
    }
}
