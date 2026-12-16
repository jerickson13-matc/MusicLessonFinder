package com.jackerickson.musiclessonfinder.persistence;

import jakarta.persistence.criteria.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;

import org.hibernate.query.criteria.HibernateCriteriaBuilder;

import java.util.List;

/**
 * Reusable Hibernate DAO that provides create, read, update, delete and
 * search operations for any entity type.
 *
 * @param <T> the entity type
 */
public class GenericDao<T> {
    private Class<T> type;
    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Instantiates a new Generic dao.
     *
     * @param type the entity type
     */
    public GenericDao(Class<T> type) {
        this.type = type;
    }

    /**
     * Returns an open session from the SessionFactory.
     *
     * @return the session
     */
    private Session getSession() {
        return SessionFactoryProvider.getSessionFactory().openSession();
    }

    /**
     * Gets all entities of a given type.
     *
     * @return all entities of this type
     */
    public List<T> getAll() {
        Session session = getSession();
        CriteriaBuilder builder = session.getCriteriaBuilder();
        CriteriaQuery<T> query = builder.createQuery(type);
        Root<T> root = query.from(type);
        query.select(root);
        List<T> list = session.createQuery(query).getResultList();
        session.close();
        return list;
    }

    /**
     * Gets entity by id.
     *
     * @param id the id
     * @return the entity, or null if none has that id
     */
    public T getById(long id) {
        Session session = getSession();
        T entity = session.get(type, id);
        session.close();
        return entity;
    }

    /**
     * Updates an entity.
     *
     * @param entity the entity
     */
    public void update(T entity) {
        Session session = getSession();
        Transaction transaction = session.beginTransaction();
        session.merge(entity);
        transaction.commit();
        session.close();
    }

    /**
     * Inserts a new entity.
     *
     * @param entity the entity
     * @return the id
     */
    public long insert(T entity) {
        long id = 0;
        Session session = getSession();
        Transaction transaction = session.beginTransaction();
        id = (long) session.save(entity);
        transaction.commit();
        session.close();
        return id;
    }

    /**
     * Deletes an entity.
     *
     * @param entity the entity
     */
    public void delete(T entity) {
        Session session = getSession();
        Transaction transaction = session.beginTransaction();
        session.remove(entity);
        transaction.commit();
        session.close();
    }

    /**
     * Gets entities where a property equals the given value.
     * sample usage: getByPropertyEqual("name", "Guitar")
     *
     * @param propertyName the property to search on
     * @param value the value to match
     * @return the matching entities
     */
    public List<T> getByPropertyEqual(String propertyName, Object value) {
        Session session = getSession();

        logger.debug("Searching for " + type.getSimpleName() + " with " + propertyName + " = " + value);

        HibernateCriteriaBuilder builder = session.getCriteriaBuilder();
        CriteriaQuery<T> query = builder.createQuery(type);
        Root<T> root = query.from(type);
        query.select(root).where(builder.equal(root.get(propertyName), value));
        List<T> results = session.createSelectionQuery(query).getResultList();

        session.close();
        return results;
    }

    /**
     * Gets entities where a property equals the given value and the location
     * is within a distance of a point, using MySQL's ST_Distance_Sphere().
     *
     * @param propertyName the property to search on
     * @param value the value to match
     * @param locationProperty the property that has latitude and longitude fields, e.g. "teacher"
     * @param latitude the search latitude
     * @param longitude the search longitude
     * @param radiusMeters the maximum distance in meters
     * @return the matching entities
     */
    public List<T> getByPropertyEqualWithinDistance(String propertyName,
                                                    Object value,
                                                    String locationProperty,
                                                    double latitude,
                                                    double longitude,
                                                    double radiusMeters) {
        Session session = getSession();

        logger.debug("Searching for " + type.getSimpleName() + " with " + propertyName + " = " + value
                + " within " + radiusMeters + " meters of " + latitude + ", " + longitude);

        HibernateCriteriaBuilder builder = session.getCriteriaBuilder();
        CriteriaQuery<T> query = builder.createQuery(type);
        Root<T> root = query.from(type);

        Path<Object> location = root.get(locationProperty);

        Expression<Object> locationPoint = builder.function("POINT", Object.class,
                location.get("longitude"), location.get("latitude"));
        Expression<Object> searchPoint = builder.function("POINT", Object.class,
                builder.literal(longitude), builder.literal(latitude));
        Expression<Double> distance = builder.function("ST_Distance_Sphere",
                Double.class, locationPoint, searchPoint);

        query.select(root).where(
                builder.equal(root.get(propertyName), value),
                builder.le(distance, radiusMeters));
        query.orderBy(builder.asc(distance));
        List<T> results = session.createSelectionQuery(query).getResultList();

        session.close();
        return results;
    }
}
