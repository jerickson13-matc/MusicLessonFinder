package com.jackerickson.musiclessonfinder.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents a student profile in Music Lesson Finder.
 */
@Entity(name = "Student")
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "display_name", nullable = false, length = 100)
    private String displayName;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "contact_email", length = 255)
    private String contactEmail;

    @Column(name = "profile_picture_url", length = 500)
    private String profilePictureUrl;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "student_instruments",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "instrument_id")
    )
    private Set<Instrument> instruments = new HashSet<>();

    /**
     * Instantiates a new Student.
     */
    public Student() {
    }

    /**
     * Instantiates a new Student with a user and display name.
     *
     * @param user the associated user
     * @param displayName the student's display name
     */
    public Student(User user, String displayName) {
        this.user = user;
        this.displayName = displayName;
    }

    /**
     * Gets the student id.
     *
     * @return the student id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the student id.
     *
     * @param id the student id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the associated user.
     *
     * @return the user
     */
    public User getUser() {
        return user;
    }

    /**
     * Sets the associated user.
     *
     * @param user the user
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Gets the student's display name.
     *
     * @return the display name
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Sets the student's display name.
     *
     * @param displayName the display name
     */
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Gets the phone number.
     *
     * @return the phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the phone number.
     *
     * @param phoneNumber the phone number
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Gets the contact email.
     *
     * @return the contact email
     */
    public String getContactEmail() {
        return contactEmail;
    }

    /**
     * Sets the contact email.
     *
     * @param contactEmail the contact email
     */
    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    /**
     * Gets the profile picture URL.
     *
     * @return the profile picture URL
     */
    public String getProfilePictureUrl() {
        return profilePictureUrl;
    }

    /**
     * Sets the profile picture URL.
     *
     * @param profilePictureUrl the profile picture URL
     */
    public void setProfilePictureUrl(String profilePictureUrl) {
        this.profilePictureUrl = profilePictureUrl;
    }

    /**
     * Gets the instruments the student is interested in learning.
     *
     * @return the student's instruments
     */
    public Set<Instrument> getInstruments() {
        return instruments;
    }

    /**
     * Sets the instruments the student is interested in learning.
     *
     * @param instruments the student's instruments
     */
    public void setInstruments(Set<Instrument> instruments) {
        this.instruments = instruments;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", displayName='" + displayName + '\'' +
                '}';
    }
}
