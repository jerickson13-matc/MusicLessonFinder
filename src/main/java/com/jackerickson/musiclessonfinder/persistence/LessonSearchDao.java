package com.jackerickson.musiclessonfinder.persistence;

import com.jackerickson.musiclessonfinder.entity.Lesson;
import org.hibernate.Session;

import java.util.List;

/**
 * Handles database searches for music lessons.
 */
public class LessonSearchDao {

    /**
     * Searches for active, upcoming lessons by instrument
     * and distance from a location.
     *
     * @param instrument the instrument name
     * @param latitude the search latitude
     * @param longitude the search longitude
     * @param radiusMiles the search distance in miles
     * @return the matching lessons
     */
    public List<Lesson> searchLessons(String instrument,
                                      double latitude,
                                      double longitude,
                                      int radiusMiles) {

        // The search function for distances between two points was found here
        // https://dev.mysql.com/doc/refman/8.4/en/spatial-convenience-functions.html
        String sql = "SELECT l.* " +
                "FROM lessons l " +
                "JOIN instruments i ON l.instrument_id = i.id " +
                "JOIN teachers t ON l.teacher_id = t.id " +
                "WHERE LOWER(i.name) = LOWER(:instrument) " +
                "AND l.is_active = 1 " +
                "AND l.start_datetime > NOW() " +
                "AND t.latitude IS NOT NULL " +
                "AND t.longitude IS NOT NULL " +
                "AND ST_Distance_Sphere(" +
                "POINT(t.longitude, t.latitude), " +
                "POINT(:longitude, :latitude)" +
                ") <= :radiusMeters";

        // Convert the selected distance from miles to meters for the sql search function
        double radiusMeters = radiusMiles * 1609.344;

        try (Session session = SessionFactoryProvider
                .getSessionFactory().openSession()) {

            return session.createNativeQuery(sql, Lesson.class)
                    .setParameter("instrument", instrument)
                    .setParameter("latitude", latitude)
                    .setParameter("longitude", longitude)
                    .setParameter("radiusMeters", radiusMeters)
                    .getResultList();
        }
    }
}
