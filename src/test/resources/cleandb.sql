DELETE FROM saved_lessons;
DELETE FROM enrollments;
DELETE FROM lessons;
DELETE FROM teacher_instruments;
DELETE FROM student_instruments;
DELETE FROM students;
DELETE FROM teachers;
DELETE FROM users;
DELETE FROM instruments;

INSERT INTO instruments (id, name) VALUES
        (1, 'Guitar'),
        (2, 'Piano'),
        (3, 'Drums');

-- Users 1-2 are students, 3-5 are teachers, 6 has no profile
INSERT INTO users (id, cognito_sub) VALUES
        (1, 'test-cognito-sub-1'),
        (2, 'test-cognito-sub-2'),
        (3, 'test-cognito-sub-3'),
        (4, 'test-cognito-sub-4'),
        (5, 'test-cognito-sub-5'),
        (6, 'test-cognito-sub-6');

INSERT INTO students (id, user_id, display_name, phone_number, contact_email) VALUES
        (1, 1, 'Test Student One', '6085551234', 'student1@example.com'),
        (2, 2, 'Test Student Two', NULL, NULL);

-- Teacher 1 is in Madison, teacher 2 is about 133 miles north, teacher 3 has no lessons
INSERT INTO teachers (id, user_id, display_name, about_me, years_experience, zip_code, city, state, latitude, longitude) VALUES
        (1, 3, 'Test Teacher One', 'I teach guitar lessons.', 5, '53703', 'Madison', 'WI', 43.079575, -89.378389),
        (2, 4, 'Test Teacher Two', NULL, NULL, NULL, NULL, NULL, 45.000000, -89.378389),
        (3, 5, 'Test Teacher Three', NULL, NULL, NULL, NULL, NULL, NULL, NULL);

INSERT INTO lessons (id, teacher_id, instrument_id, title, description, price, start_datetime, duration_minutes, max_students, is_active) VALUES
        (1, 1, 1, 'Beginner Guitar', 'Introduction to guitar.', 45.00, '2027-01-10 14:00:00', 60, 1, 1),
        (2, 1, 2, 'Beginner Piano', NULL, 50.00, '2027-01-11 15:00:00', 45, 1, 1),
        (3, 2, 1, 'Far Guitar', NULL, 40.00, '2027-01-12 16:00:00', 60, 1, 1),
        (4, 1, 1, 'Inactive Guitar', NULL, 35.00, '2027-01-13 17:00:00', 60, 1, 0);

INSERT INTO enrollments (id, student_id, lesson_id, enrolled_at, status) VALUES
        (1, 1, 1, '2026-12-01 10:00:00', 'ENROLLED'),
        (2, 1, 2, '2026-12-01 10:00:00', 'ENROLLED');

INSERT INTO saved_lessons (id, student_id, lesson_id) VALUES
        (1, 1, 1),
        (2, 1, 2);