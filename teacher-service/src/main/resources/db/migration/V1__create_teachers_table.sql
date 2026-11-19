CREATE TABLE teachers (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(255) NOT NULL,
  last_name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  phone_number VARCHAR(255),
  gender VARCHAR(255),
  qualification VARCHAR(255) NOT NULL,
  specialization VARCHAR(255),
  experience_years INT,
  joining_date DATE,
  department_id BIGINT,
  status VARCHAR(255) NOT NULL,
  created_at TIMESTAMP NOT NULL,
  updated_at TIMESTAMP NOT NULL
);
CREATE INDEX idx_teachers_department_id ON teachers(department_id);
CREATE INDEX idx_teachers_specialization ON teachers(specialization);
