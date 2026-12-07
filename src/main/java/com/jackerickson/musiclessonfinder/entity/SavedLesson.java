package com.jackerickson.musiclessonfinder.entity;

import jakarta.persistence.*;

/**
 * Represents a music lesson saved by a student.
 */
@Entity(name = "SavedLesson")
@Table(name = "saved_lessons")
public class SavedLesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "lesson_id", nullable = false)
    private Lesson lesson;

    /**
     * Instantiates a new SavedLesson.
     */
    public SavedLesson() {
    }

    /**
     * Instantiates a new SavedLesson with a student and lesson.
     *
     * @param student the student saving the lesson
     * @param lesson the lesson being saved
     */
    public SavedLesson(Student student, Lesson lesson) {
        this.student = student;
        this.lesson = lesson;
    }

    /**
     * Gets the saved lesson id.
     *
     * @return the saved lesson id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the saved lesson id.
     *
     * @param id the saved lesson id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the student.
     *
     * @return the student
     */
    public Student getStudent() {
        return student;
    }

    /**
     * Sets the student.
     *
     * @param student the student
     */
    public void setStudent(Student student) {
        this.student = student;
    }

    /**
     * Gets the lesson.
     *
     * @return the lesson
     */
    public Lesson getLesson() {
        return lesson;
    }

    /**
     * Sets the lesson.
     *
     * @param lesson the lesson
     */
    public void setLesson(Lesson lesson) {
        this.lesson = lesson;
    }

    @Override
    public String toString() {
        return "SavedLesson{" +
                "id=" + id +
                '}';
    }
}
