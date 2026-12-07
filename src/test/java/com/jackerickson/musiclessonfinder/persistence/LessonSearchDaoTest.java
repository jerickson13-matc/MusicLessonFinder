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
 * Tests searching for lessons by instrument and distance.
 */
public class LessonSearchDaoTest {

    LessonSearchDao searchDao;

    /**
     * Resets the database and creates lessons for testing.
     */
    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleanDB.sql");

        searchDao = new LessonSearchDao();

        GenericDao<User> userDao = new GenericDao<>(User.class);
        GenericDao<Teacher> teacherDao = new GenericDao<>(Teacher.class);
        GenericDao<Instrument> instrumentDao = new GenericDao<>(Instrument.class);
        GenericDao<Lesson> lessonDao = new GenericDao<>(Lesson.class);

        // Create a teacher near the searched coordinates
        Teacher nearbyTeacher = new Teacher(
                userDao.getById(1L), "Nearby Teacher"
        );

        nearbyTeacher.setLatitude(new BigDecimal("43.079575"));
        nearbyTeacher.setLongitude(new BigDecimal("-89.378389"));

        teacherDao.insert(nearbyTeacher);

        // Create a teacher farther away
        Teacher farTeacher = new Teacher(
                userDao.getById(2L), "Far Teacher"
        );

        farTeacher.setLatitude(new BigDecimal("45.000000"));
        farTeacher.setLongitude(new BigDecimal("-89.378389"));

        teacherDao.insert(farTeacher);

        Instrument guitar = instrumentDao.getById(1L);
        Instrument piano = instrumentDao.getById(2L);

        LocalDateTime futureDate = LocalDateTime.now().plusDays(7);

        // Nearby Guitar lesson
        Lesson nearbyGuitar = new Lesson(
                nearbyTeacher,
                guitar,
                "Nearby Guitar",
                new BigDecimal("45.00"),
                futureDate,
                60
        );

        lessonDao.insert(nearbyGuitar);

        // Nearby Piano lesson
        Lesson nearbyPiano = new Lesson(
                nearbyTeacher,
                piano,
                "Nearby Piano",
                new BigDecimal("50.00"),
                futureDate,
                60
        );

        lessonDao.insert(nearbyPiano);

        // Guitar lesson outside the 25-mile radius
        Lesson farGuitar = new Lesson(
                farTeacher,
                guitar,
                "Far Guitar",
                new BigDecimal("40.00"),
                futureDate,
                60
        );

        lessonDao.insert(farGuitar);

        // Inactive Guitar lesson
        Lesson inactiveGuitar = new Lesson(
                nearbyTeacher,
                guitar,
                "Inactive Guitar",
                new BigDecimal("35.00"),
                futureDate,
                60
        );

        inactiveGuitar.setActive(false);
        lessonDao.insert(inactiveGuitar);

        // Guitar lesson that already took place
        Lesson pastGuitar = new Lesson(
                nearbyTeacher,
                guitar,
                "Past Guitar",
                new BigDecimal("30.00"),
                LocalDateTime.now().minusDays(7),
                60
        );

        lessonDao.insert(pastGuitar);
    }

    /**
     * Tests finding nearby Guitar lessons.
     */
    @Test
    void searchNearbyGuitarLessons() {
        List<Lesson> lessons = searchDao.searchLessons(
                "Guitar",
                43.079575,
                -89.378389,
                25
        );

        assertEquals(1, lessons.size());
        assertEquals("Nearby Guitar", lessons.get(0).getTitle());
    }

    /**
     * Tests including farther lessons when the radius increases.
     */
    @Test
    void searchLargerRadius() {
        List<Lesson> lessons = searchDao.searchLessons(
                "Guitar",
                43.079575,
                -89.378389,
                150
        );

        assertEquals(2, lessons.size());
    }

    /**
     * Tests searching for a different instrument.
     */
    @Test
    void searchPianoLessons() {
        List<Lesson> lessons = searchDao.searchLessons(
                "Piano",
                43.079575,
                -89.378389,
                25
        );

        assertEquals(1, lessons.size());
        assertEquals("Nearby Piano", lessons.get(0).getTitle());
    }
}