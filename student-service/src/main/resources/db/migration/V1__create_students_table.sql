CREATE TABLE students (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(255) NOT NULL,
  last_name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  phone_number VARCHAR(255),
  gender VARCHAR(255),
  date_of_birth DATE,
  address VARCHAR(300),
  city VARCHAR(255),
  state VARCHAR(255),
  country VARCHAR(255),
  postal_code VARCHAR(255),
  admission_date DATE,
  course VARCHAR(255) NOT NULL,
  department_id BIGINT,
  status VARCHAR(255) NOT NULL,
  created_at TIMESTAMP NOT NULL,
  updated_at TIMESTAMP NOT NULL
);
CREATE INDEX idx_students_department_id ON students(department_id);
CREATE INDEX idx_students_city ON students(city);
CREATE INDEX idx_students_course ON students(course);
