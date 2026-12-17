# Music Lesson Finder - Individual Project

## Problem Statement

Finding local music teachers can be challenging, as information about instructors, pricing, and available lessons is often spread across multiple websites and social media platforms. Teachers also rely on word of mouth or personal advertising to find new students.

Music Lesson Finder is a web application designed to connect students with local music teachers. The application allows students to search for lessons by instrument, ZIP code, and distance, similar to Indeed's location-based search. Teachers can create profiles and post lesson listings containing descriptions, pricing, and duration.

The goal of Music Lesson Finder is to make finding local music lessons easier for students while providing teachers with a centralized platform to advertise their services.
## Demo

[Watch the demo video](https://youtu.be/BmnOdk2-5_Q)

## Project Technologies/Techniques

- **Security/Authentication**
    - AWS Cognito
- **com.jackerickson.musiclessonfinder.test.util.Database**
    - MySQL 8.x
- **ORM Framework**
    - Hibernate 6
- **Dependency Management**
    - Maven
- **Web Services Consumed Using Java**
    - [Geocodio](https://www.geocod.io/) - converts ZIP codes to latitude and longitude for location-based search
- **Backend**
    - Java
- **Frontend**
  - HTML, CSS
    - Bootstrap
- **Logging**
    - Log4j2
- **Hosting**
    - AWS Elastic Beanstalk (Tomcat) and AWS RDS (MySQL)
- **Unit Testing**
    - JUnit
- **IDE**
    - IntelliJ IDEA

## Project Features

- User registration and authentication through AWS Cognito
- Student and teacher profile creation and management
- Teachers can create, update, and delete lesson listings
- Search for music lessons by instrument, ZIP code, and distance radius
- Sort search results by distance or price
- View lesson details and public teacher profiles
- Students can sign up for lessons and withdraw from them

## Design

* [User Stories](DesignDocuments/userStories.md)
* [Screen Design](DesignDocuments/Screens.md)
* [Database Design](DesignDocuments/MusicLessonFinderERD.png)

## [Project Plan](ProjectPlan.md)

## Progress

#### [TimeLog](TimeLog.md)