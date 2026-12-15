CREATE DATABASE IF NOT EXISTS online_exam CHARACTER SET utf8mb4;
USE online_exam;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password_hash CHAR(64) NOT NULL,
  role ENUM('ADMIN','STUDENT') NOT NULL DEFAULT 'STUDENT',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS questions (
  id INT AUTO_INCREMENT PRIMARY KEY,
  question_text TEXT NOT NULL,
  option_a VARCHAR(255) NOT NULL,
  option_b VARCHAR(255) NOT NULL,
  option_c VARCHAR(255) NOT NULL,
  option_d VARCHAR(255) NOT NULL,
  correct_option CHAR(1) NOT NULL CHECK (correct_option IN ('A','B','C','D'))
);

CREATE TABLE IF NOT EXISTS results (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  score INT NOT NULL,
  total INT NOT NULL,
  taken_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS result_answers (
  id INT AUTO_INCREMENT PRIMARY KEY,
  result_id INT NOT NULL,
  question_id INT NOT NULL,
  selected_option CHAR(1) NULL,
  FOREIGN KEY (result_id) REFERENCES results(id) ON DELETE CASCADE,
  FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE
);

-- Default admin: admin@exam.com / admin123  (change after first login)
INSERT INTO users(name,email,password_hash,role) VALUES ('Administrator','admin@exam.com','240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9','ADMIN')
  ON DUPLICATE KEY UPDATE email=email;

INSERT INTO questions(question_text,option_a,option_b,option_c,option_d,correct_option) VALUES
('Which interface must a Java class implement to handle HTTP requests as a servlet?','Runnable','Servlet','Serializable','Comparable','B'),
('Which JDBC class is used to execute a precompiled, parameterised SQL statement?','Statement','PreparedStatement','ResultSet','DriverManager','B'),
('In MVC, which component renders the user interface?','Model','View','Controller','DAO','B'),
('Which object is used to track a user across multiple requests?','HttpSession','ServletConfig','RequestDispatcher','PageContext','A'),
('Which HTTP method should be used to submit a login form securely?','GET','HEAD','POST','OPTIONS','C');
