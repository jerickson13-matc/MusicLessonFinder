package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.*;
import com.jackerickson.musiclessonfinder.test.util.Database;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests CRUD operations for the SavedLesson entity.
 */
public class SavedLessonDaoTest {

    GenericDao<SavedLesson> dao;
    GenericDao<Student> studentDao;
    GenericDao<Lesson> lessonDao;

    /**
     * Resets the database and creates test saved lessons.
     */
    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleandb.sql");

        dao = new GenericDao<>(SavedLesson.class);
        studentDao = new GenericDao<>(Student.class);
        lessonDao = new GenericDao<>(Lesson.class);
    }

    /**
     * Tests retrieving a saved lesson and its relationships.
     */
    @Test
    void getByIdSuccess() {
        SavedLesson savedLesson = dao.getById(1L);

        assertNotNull(savedLesson);
        assertEquals("Test Student One", savedLesson.getStudent().getDisplayName());
        assertEquals("Beginner Guitar", savedLesson.getLesson().getTitle());
        assertEquals(1L, savedLesson.getLesson().getId().longValue());
    }

    /**
     * Tests updating a saved lesson.
     */
    @Test
    void update() {
        SavedLesson savedLesson = dao.getById(1L);
        Student secondStudent = studentDao.getById(2L);

        savedLesson.setStudent(secondStudent);

        dao.update(savedLesson);

        SavedLesson updatedSavedLesson = dao.getById(1L);

        assertEquals(2L, updatedSavedLesson.getStudent().getId().longValue());
        assertEquals(1L, updatedSavedLesson.getLesson().getId().longValue());
    }

    /**
     * Tests inserting a new saved lesson.
     */
    @Test
    void insert() {
        Student student = studentDao.getById(2L);
        Lesson lesson = lessonDao.getById(2L);

        SavedLesson savedLesson = new SavedLesson(student, lesson);

        long insertedId = dao.insert(savedLesson);

        assertTrue(insertedId > 0);

        SavedLesson insertedSavedLesson = dao.getById(insertedId);

        assertNotNull(insertedSavedLesson);
        assertEquals(2L, insertedSavedLesson.getStudent().getId().longValue());
        assertEquals(2L, insertedSavedLesson.getLesson().getId().longValue());

    }

    /**
     * Tests deleting a saved lesson.
     */
    @Test
    void delete() {
        SavedLesson savedLesson = dao.getById(2L);

        dao.delete(savedLesson);

        assertNull(dao.getById(2L));
        assertNotNull(lessonDao.getById(2L));
        assertNotNull(studentDao.getById(1L));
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
