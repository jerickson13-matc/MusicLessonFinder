package com.jackerickson.musiclessonfinder.entity;

import jakarta.persistence.*;

/**
 * Represents a user authenticated through AWS Cognito.
 */
@Entity(name = "User")
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cognito_sub", nullable = false, unique = true, length = 64)
    private String cognitoSub;

    @OneToOne(mappedBy = "user", fetch = FetchType.EAGER)
    private Student student;

    @OneToOne(mappedBy = "user", fetch = FetchType.EAGER)
    private Teacher teacher;

    /**
     * Instantiates a new User.
     */
    public User() {
    }

    /**
     * Instantiates a new User with a Cognito identifier.
     *
     * @param cognitoSub the user's Cognito identifier
     */
    public User(String cognitoSub) {
        this.cognitoSub = cognitoSub;
    }

    /**
     * Gets the user id.
     *
     * @return the user id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the user id.
     *
     * @param id the user id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the Cognito identifier.
     *
     * @return the Cognito identifier
     */
    public String getCognitoSub() {
        return cognitoSub;
    }

    /**
     * Sets the Cognito identifier.
     *
     * @param cognitoSub the Cognito identifier
     */
    public void setCognitoSub(String cognitoSub) {
        this.cognitoSub = cognitoSub;
    }

    /**
     * Gets the associated student profile.
     *
     * @return the student profile
     */
    public Student getStudent() {
        return student;
    }

    /**
     * Sets the associated student profile.
     *
     * @param student the student profile
     */
    public void setStudent(Student student) {
        this.student = student;
    }

    /**
     * Gets the associated teacher profile.
     *
     * @return the teacher profile
     */
    public Teacher getTeacher() {
        return teacher;
    }

    /**
     * Sets the associated teacher profile.
     *
     * @param teacher the teacher profile
     */
    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", cognitoSub='" + cognitoSub + '\'' +
                '}';
    }
}
