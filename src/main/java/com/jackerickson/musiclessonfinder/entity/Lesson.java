package com.jackerickson.musiclessonfinder.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Represents a music lesson offered by a teacher.
 */
@Entity(name = "Lesson")
@Table(name = "lessons")
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @ManyToOne(optional = false)
    @JoinColumn(name = "instrument_id", nullable = false)
    private Instrument instrument;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "price", nullable = false, precision = 8, scale = 2)
    private BigDecimal price;

    @Column(name = "start_datetime", nullable = false)
    private LocalDateTime startDatetime;

    @Column(name = "duration_minutes", nullable = false)
    private int durationMinutes;

    @Column(name = "max_students", nullable = false)
    private int maxStudents = 1;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    /**
     * Instantiates a new Lesson.
     */
    public Lesson() {
    }

    /**
     * Instantiates a new Lesson with required information.
     *
     * @param teacher the teacher offering the lesson
     * @param instrument the instrument being taught
     * @param title the lesson title
     * @param price the lesson price
     * @param startDatetime the starting date and time
     * @param durationMinutes the lesson duration in minutes
     */
    public Lesson(Teacher teacher, Instrument instrument, String title,
                  BigDecimal price, LocalDateTime startDatetime,
                  int durationMinutes) {
        this.teacher = teacher;
        this.instrument = instrument;
        this.title = title;
        this.price = price;
        this.startDatetime = startDatetime;
        this.durationMinutes = durationMinutes;
    }

    /**
     * Gets the lesson id.
     *
     * @return the lesson id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the lesson id.
     *
     * @param id the lesson id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the teacher.
     *
     * @return the teacher
     */
    public Teacher getTeacher() {
        return teacher;
    }

    /**
     * Sets the teacher.
     *
     * @param teacher the teacher
     */
    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    /**
     * Gets the instrument.
     *
     * @return the instrument
     */
    public Instrument getInstrument() {
        return instrument;
    }

    /**
     * Sets the instrument.
     *
     * @param instrument the instrument
     */
    public void setInstrument(Instrument instrument) {
        this.instrument = instrument;
    }

    /**
     * Gets the lesson title.
     *
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the lesson title.
     *
     * @param title the title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the lesson description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the lesson description.
     *
     * @param description the description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the lesson price.
     *
     * @return the price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * Sets the lesson price.
     *
     * @param price the price
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * Gets the lesson starting date and time.
     *
     * @return the starting date and time
     */
    public LocalDateTime getStartDatetime() {
        return startDatetime;
    }

    /**
     * Sets the lesson starting date and time.
     *
     * @param startDatetime the starting date and time
     */
    public void setStartDatetime(LocalDateTime startDatetime) {
        this.startDatetime = startDatetime;
    }

    /**
     * Gets the lesson duration in minutes.
     *
     * @return the duration in minutes
     */
    public int getDurationMinutes() {
        return durationMinutes;
    }

    /**
     * Sets the lesson duration in minutes.
     *
     * @param durationMinutes the duration in minutes
     */
    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    /**
     * Gets the maximum number of students.
     *
     * @return the maximum number of students
     */
    public int getMaxStudents() {
        return maxStudents;
    }

    /**
     * Sets the maximum number of students.
     *
     * @param maxStudents the maximum number of students
     */
    public void setMaxStudents(int maxStudents) {
        this.maxStudents = maxStudents;
    }

    /**
     * Checks whether the lesson is active.
     *
     * @return true if the lesson is active
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Sets whether the lesson is active.
     *
     * @param active whether the lesson is active
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", price=" + price +
                ", startDatetime=" + startDatetime +
                '}';
    }
}
