package com.jackerickson.musiclessonfinder.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents a teacher profile in Music Lesson Finder.
 */
@Entity(name = "Teacher")
@Table(name = "teachers")
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "display_name", nullable = false, length = 100)
    private String displayName;

    @Column(name = "about_me", columnDefinition = "TEXT")
    private String aboutMe;

    @Column(name = "years_experience")
    private Integer yearsExperience;

    @Column(name = "profile_picture_url", length = 500)
    private String profilePictureUrl;

    @Column(name = "zip_code", length = 5)
    private String zipCode;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "state", length = 2)
    private String state;

    @Column(name = "latitude", precision = 9, scale = 6)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 9, scale = 6)
    private BigDecimal longitude;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "teacher_instruments",
            joinColumns = @JoinColumn(name = "teacher_id"),
            inverseJoinColumns = @JoinColumn(name = "instrument_id")
    )
    private Set<Instrument> instruments = new HashSet<>();

    /**
     * Instantiates a new Teacher.
     */
    public Teacher() {
    }

    /**
     * Instantiates a new Teacher with a user and display name.
     *
     * @param user the associated user
     * @param displayName the teacher's display name
     */
    public Teacher(User user, String displayName) {
        this.user = user;
        this.displayName = displayName;
    }

    /**
     * Gets the teacher id.
     *
     * @return the teacher id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the teacher id.
     *
     * @param id the teacher id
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
     * Gets the teacher's display name.
     *
     * @return the display name
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Sets the teacher's display name.
     *
     * @param displayName the display name
     */
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Gets the about me description.
     *
     * @return the about me description
     */
    public String getAboutMe() {
        return aboutMe;
    }

    /**
     * Sets the about me description.
     *
     * @param aboutMe the about me description
     */
    public void setAboutMe(String aboutMe) {
        this.aboutMe = aboutMe;
    }

    /**
     * Gets the years of teaching experience.
     *
     * @return the years of experience
     */
    public Integer getYearsExperience() {
        return yearsExperience;
    }

    /**
     * Sets the years of teaching experience.
     *
     * @param yearsExperience the years of experience
     */
    public void setYearsExperience(Integer yearsExperience) {
        this.yearsExperience = yearsExperience;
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
     * Gets the ZIP code.
     *
     * @return the ZIP code
     */
    public String getZipCode() {
        return zipCode;
    }

    /**
     * Sets the ZIP code.
     *
     * @param zipCode the ZIP code
     */
    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    /**
     * Gets the city.
     *
     * @return the city
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city.
     *
     * @param city the city
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the state.
     *
     * @return the state
     */
    public String getState() {
        return state;
    }

    /**
     * Sets the state.
     *
     * @param state the state
     */
    public void setState(String state) {
        this.state = state;
    }

    /**
     * Gets the latitude.
     *
     * @return the latitude
     */
    public BigDecimal getLatitude() {
        return latitude;
    }

    /**
     * Sets the latitude.
     *
     * @param latitude the latitude
     */
    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    /**
     * Gets the longitude.
     *
     * @return the longitude
     */
    public BigDecimal getLongitude() {
        return longitude;
    }

    /**
     * Sets the longitude.
     *
     * @param longitude the longitude
     */
    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    /**
     * Gets the instruments the teacher teaches.
     *
     * @return the teacher's instruments
     */
    public Set<Instrument> getInstruments() {
        return instruments;
    }

    /**
     * Sets the instruments the teacher teaches.
     *
     * @param instruments the teacher's instruments
     */
    public void setInstruments(Set<Instrument> instruments) {
        this.instruments = instruments;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", displayName='" + displayName + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                '}';
    }
}
