
CREATE DATABASE university;
USE university;

CREATE TABLE students (
    student_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL
);

CREATE TABLE student_profiles (
    profile_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT UNIQUE NOT NULL,
    phone VARCHAR(30),
    address VARCHAR(255),
    CONSTRAINT fk_profile_student
        FOREIGN KEY (student_id) REFERENCES students(student_id)
);

CREATE TABLE courses (
    course_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(150) NOT NULL,
    course_code VARCHAR(20) UNIQUE NOT NULL
);

CREATE TABLE departments (
    department_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL
);


CREATE TABLE professors (
    professor_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department_id BIGINT,
    email VARCHAR(150) UNIQUE NOT NULL,
    CONSTRAINT fk_professor_department
        FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

-- allows a student to enrol in the same course more than once, provided the enrolments are in different semesters.
CREATE TABLE enrollments (
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    semester_code VARCHAR(20) NOT NULL,
    enrollment_date DATE,
    grade VARCHAR(5),
    PRIMARY KEY (
        student_id,
        course_id,
        semester_code
    ),
    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id) REFERENCES students(student_id),
    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

CREATE TABLE teaching_schedule(
    professor_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    semester_code VARCHAR(20) NOT NULL,

    PRIMARY KEY (
        professor_id,
        course_id,
        semester_code
    ),
    CONSTRAINT fk_schedule_professor
        FOREIGN KEY (professor_id) REFERENCES professors(professor_id),
    CONSTRAINT fk_schedule_course
        FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

CREATE TABLE employees (
    employee_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    manager_id BIGINT NULL,
    CONSTRAINT fk_employee_manager
        FOREIGN KEY (manager_id) REFERENCES employees(employee_id)
);

