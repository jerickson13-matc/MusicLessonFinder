DELETE FROM saved_lessons;
DELETE FROM enrollments;
DELETE FROM lessons;
DELETE FROM teacher_instruments;
DELETE FROM student_instruments;
DELETE FROM students;
DELETE FROM teachers;
DELETE FROM users;
DELETE FROM instruments;

INSERT INTO instruments (id, name) VALUES(1, 'Guitar'),(2, 'Piano'),(3, 'Drums');

INSERT INTO users (id, cognito_sub) VALUES (1, 'test-cognito-sub-1'), (2, 'test-cognito-sub-2'), (3, 'test-cognito-sub-3');