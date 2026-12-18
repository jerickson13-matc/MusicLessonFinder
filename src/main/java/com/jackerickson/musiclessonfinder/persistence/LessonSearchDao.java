package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.Lesson;
import com.jackerickson.musiclessonfinder.entity.Instrument;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles database searches for music lessons.
 */
public class LessonSearchDao {

    private static final double METERS_PER_MILE = 1609.344;

    private final GenericDao<Instrument> instrumentDao = new GenericDao<>(Instrument.class);
    private final GenericDao<Lesson> lessonDao = new GenericDao<>(Lesson.class);

    /**
     * Searches for lessons by instrument within a distance of a location.
     *
     * @param instrumentId the instrument id
     * @param latitude the search latitude
     * @param longitude the search longitude
     * @param radiusMiles the search distance in miles
     * @return the matching lessons
     */
    public List<Lesson> searchLessons(long instrumentId,
                                      double latitude,
                                      double longitude,
                                      int radiusMiles) {

        Instrument instrument = instrumentDao.getById(instrumentId);

        if (instrument == null) {
            return new ArrayList<>();
        }

        List<Lesson> lessons = lessonDao.getByPropertyEqualWithinDistance(
                "instrument",
                instrument,
                "teacher",
                latitude,
                longitude,
                radiusMiles * METERS_PER_MILE
        );
        // Only return active lessons
        lessons.removeIf(lesson -> !lesson.isActive());

        return lessons;
    }
}
