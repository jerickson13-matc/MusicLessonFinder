package com.jackerickson.musiclessonfinder.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Represents a student's enrollment in a music lesson.
 */
@Entity(name = "Enrollment")
@Table(name = "enrollments")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "lesson_id", nullable = false)
    private Lesson lesson;

    @Column(name = "enrolled_at", nullable = false)
    private LocalDateTime enrolledAt = LocalDateTime.now();

    @Column(name = "status", nullable = false, length = 20)
    private String status = "ENROLLED";

    /**
     * Instantiates a new Enrollment.
     */
    public Enrollment() {
    }

    /**
     * Instantiates a new Enrollment with a student and lesson.
     *
     * @param student the student
     * @param lesson the lesson
     */
    public Enrollment(Student student, Lesson lesson) {
        this.student = student;
        this.lesson = lesson;
    }

    /**
     * Gets the enrollment id.
     *
     * @return the enrollment id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the enrollment id.
     *
     * @param id the enrollment id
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

    /**
     * Gets the enrollment date and time.
     *
     * @return the enrollment date and time
     */
    public LocalDateTime getEnrolledAt() {
        return enrolledAt;
    }

    /**
     * Sets the enrollment date and time.
     *
     * @param enrolledAt the enrollment date and time
     */
    public void setEnrolledAt(LocalDateTime enrolledAt) {
        this.enrolledAt = enrolledAt;
    }

    /**
     * Gets the enrollment status.
     *
     * @return the enrollment status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the enrollment status.
     *
     * @param status the enrollment status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "id=" + id +
                ", enrolledAt=" + enrolledAt +
                ", status='" + status + '\'' +
                '}';
    }
}
