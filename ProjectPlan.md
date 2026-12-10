# Project Plan

## Week 8 - Checkpoint 1 and Checkpoint 2

### Checkpoint 1
- [x] Finalize problem statement
- [x] Finalize user stories
- [x] Clearly identify MVP user stories
- [x] Complete project plan
- [x] Create screen designs
- [x] Add timelog
- [x] Push all Checkpoint 1 work to GitHub

### Checkpoint 2
- [x] Finalize database design
- [x] Create database tables in MySQL
- [x] Create Hibernate entity classes
- [x] Configure Hibernate
- [x] Implement one DAO with full CRUD
- [x] Unit test the DAO
- [x] Implement Log4J2
- [x] Push all Checkpoint 2 work to GitHub

### Database, Hibernate, and Testing
- [x] Create Hibernate entities for all database tables
- [x] Implement reusable `GenericDao` CRUD operations
- [x] Set up a separate MySQL test database
- [x] Run DAO tests successfully (39 passed)
- [ ] Add tests for new features as they are completed

### AWS Deployment
- [x] Set up AWS Elastic Beanstalk with Tomcat
- [x] Set up AWS RDS MySQL database
- [x] Build and deploy the application to AWS
- [x] Test database connection and lesson search on AWS
- [ ] Deploy and test the final application on AWS

### AWS Cognito Authentication
- [x] Set up AWS Cognito user pool and app client
- [x] Configure login, signup, and callback URLs
- [x] Implement authentication using `LogIn.java` and `Auth.java`
- [x] Connect Cognito accounts to MySQL users
- [x] Store user sessions and test login
- [ ] Add and test logout and password reset

### Lesson Search and Geocodio
- [x] Create `GeocodioDao.java` and supporting classes
- [x] Set up Geocodio API integration
- [x] Create `SearchServlet.java` and search form
- [x] Search lessons by instrument, ZIP code, and radius
- [x] Display matching lessons in `results.jsp`
- [x] Save teacher coordinates using Geocodio

### Student and Teacher Registration
- [x] Create `chooseAccountType.jsp`
- [x] Create `RegisterServlet.java` to display registration forms
- [x] Create Student and Teacher registration JSPs
- [x] Create Student and Teacher registration servlets
- [x] Save registration information using `GenericDao`
- [x] Test both registration processes successfully

### Student Profile
- [ ] Create `StudentProfileServlet.java`
- [ ] Display student information in `studentProfile.jsp`
- [ ] Add Edit Profile button and update functionality
- [ ] Display saved and enrolled lessons
- [ ] Allow students to remove saved lessons and withdraw
- [ ] Test Student profile functionality

### Teacher Profile
- [ ] Create `TeacherProfileServlet.java`
- [ ] Display teacher information in `teacherProfile.jsp`
- [ ] Add Edit Profile button and update functionality
- [ ] Display lessons created by the teacher
- [ ] Add Create Lesson button
- [ ] Test Teacher profile functionality

### Teacher Lesson Creation and Management
- [ ] Create `lessonForm.jsp` for lesson creation
- [ ] Create `LessonServlet.java` to save lessons
- [ ] Connect lessons to the logged-in teacher
- [ ] Validate lesson information
- [ ] Allow teachers to edit and delete lessons
- [ ] Test lesson creation and management

### Student Lesson Saving and Enrollment
- [ ] Add Save Lesson and Sign Up buttons to search results
- [ ] Create `SaveLessonServlet.java`
- [ ] Create `EnrollmentServlet.java`
- [ ] Display saved and enrolled lessons on Student profiles
- [ ] Implement removing saved lessons and withdrawing
- [ ] Test saving and enrollment functionality

### Bootstrap and Web Application Layout
- [ ] Add Bootstrap to JSP pages
- [ ] Style navigation, forms, profiles, and lesson results
- [ ] Make the application mobile-friendly
- [ ] Test page layouts and navigation

### Final Testing and Submission
- [ ] Test all application features together
- [ ] Verify user permissions and fix remaining bugs
- [ ] Deploy and test the completed application on AWS
- [ ] Update README, documentation, and time log
- [ ] Record demonstration video and prepare presentation
- [ ] Complete final submission