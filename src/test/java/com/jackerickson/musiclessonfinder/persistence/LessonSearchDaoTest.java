package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.*;
import com.jackerickson.musiclessonfinder.test.util.Database;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests searching for lessons by instrument and distance.
 */
public class LessonSearchDaoTest {

    LessonSearchDao searchDao;

    /**
     * Resets the database and creates lessons for testing.
     */
    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleandb.sql");

        searchDao = new LessonSearchDao();
    }

    /**
     * Tests finding nearby Guitar lessons.
     */
    @Test
    void searchNearbyGuitarLessons() {
        List<Lesson> lessons = searchDao.searchLessons("Guitar", 43.079575, -89.378389, 25);

        assertEquals(1, lessons.size());
        assertEquals("Beginner Guitar", lessons.get(0).getTitle());
    }

    /**
     * Tests including farther lessons when the radius increases.
     */
    @Test
    void searchLargerRadius() {
        List<Lesson> lessons = searchDao.searchLessons("Guitar", 43.079575, -89.378389, 150);

        assertEquals(2, lessons.size());
    }

    /**
     * Tests searching for a different instrument.
     */
    @Test
    void searchPianoLessons() {
        List<Lesson> lessons = searchDao.searchLessons("Piano", 43.079575, -89.378389, 25);

        assertEquals(1, lessons.size());
        assertEquals("Beginner Piano", lessons.get(0).getTitle());
    }
}