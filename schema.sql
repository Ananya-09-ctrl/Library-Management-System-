CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

CREATE TABLE IF NOT EXISTS book (
  book_id BIGINT NOT NULL AUTO_INCREMENT,
  isbn VARCHAR(20) NOT NULL,
  title VARCHAR(200) NOT NULL,
  author_name VARCHAR(150) NOT NULL,
  publisher VARCHAR(150),
  category VARCHAR(100),
  publication_year INT,
  PRIMARY KEY (book_id),
  UNIQUE KEY uk_book_isbn (isbn)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS member (
  member_id BIGINT NOT NULL AUTO_INCREMENT,
  membership_number VARCHAR(30) NOT NULL,
  full_name VARCHAR(100) NOT NULL,
  email VARCHAR(120) NOT NULL,
  phone VARCHAR(15),
  join_date DATE NOT NULL,
  member_status ENUM('ACTIVE','INACTIVE') NOT NULL,
  PRIMARY KEY (member_id),
  UNIQUE KEY uk_member_number (membership_number),
  UNIQUE KEY uk_member_email (email)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS book_copy (
  copy_id BIGINT NOT NULL AUTO_INCREMENT,
  book_id BIGINT NOT NULL,
  accession_number VARCHAR(30) NOT NULL,
  shelf_location VARCHAR(50),
  copy_status ENUM('AVAILABLE','ISSUED','MAINTENANCE') NOT NULL,
  condition_notes VARCHAR(255),
  PRIMARY KEY (copy_id),
  UNIQUE KEY uk_copy_accession (accession_number),
  CONSTRAINT fk_copy_book FOREIGN KEY (book_id) REFERENCES book (book_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS loan (
  loan_id BIGINT NOT NULL AUTO_INCREMENT,
  loan_number VARCHAR(30) NOT NULL,
  copy_id BIGINT NOT NULL,
  member_id BIGINT NOT NULL,
  issue_date DATE NOT NULL,
  due_date DATE NOT NULL,
  return_date DATE,
  loan_status ENUM('ISSUED','RETURNED') NOT NULL,
  PRIMARY KEY (loan_id),
  UNIQUE KEY uk_loan_number (loan_number),
  CONSTRAINT fk_loan_copy FOREIGN KEY (copy_id) REFERENCES book_copy (copy_id),
  CONSTRAINT fk_loan_member FOREIGN KEY (member_id) REFERENCES member (member_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS reservation (
  reservation_id BIGINT NOT NULL AUTO_INCREMENT,
  book_id BIGINT NOT NULL,
  member_id BIGINT NOT NULL,
  reservation_date DATE NOT NULL,
  expiry_date DATE,
  reservation_status ENUM('ACTIVE','CANCELLED','FULFILLED','EXPIRED') NOT NULL,
  PRIMARY KEY (reservation_id),
  CONSTRAINT fk_res_book FOREIGN KEY (book_id) REFERENCES book (book_id),
  CONSTRAINT fk_res_member FOREIGN KEY (member_id) REFERENCES member (member_id)
) ENGINE=InnoDB;

-- Sample data (use on an empty database)
INSERT INTO book (isbn, title, author_name, publisher, category, publication_year) VALUES
('9780134685991','Effective Java','Joshua Bloch','Pearson','Programming',2018),
('9780132350884','Clean Code','Robert C. Martin','Prentice Hall','Programming',2008),
('9780262033848','Introduction to Algorithms','Thomas H. Cormen','MIT Press','Computer Science',2009),
('9780143127741','The Martian','Andy Weir','Penguin','Fiction',2014),
('9780141439518','Pride and Prejudice','Jane Austen','Penguin Classics','Fiction',2002);

INSERT INTO member (membership_number, full_name, email, phone, join_date, member_status) VALUES
('M-001','Asha Rao','asha@example.com','9876543210','2026-01-10','ACTIVE'),
('M-002','Rahul Verma','rahul@example.com','9876501234','2026-02-15','ACTIVE'),
('M-003','Meera Nair','meera@example.com','9123456780','2026-03-05','ACTIVE'),
('M-004','Karan Shah','karan@example.com','9988776655','2025-11-20','INACTIVE');

INSERT INTO book_copy (book_id, accession_number, shelf_location, copy_status, condition_notes) VALUES
(1,'ACC-001','A1','ISSUED','Good'),
(1,'ACC-002','A1','AVAILABLE','Good'),
(2,'ACC-003','A2','ISSUED','Good'),
(2,'ACC-004','A2','AVAILABLE','Spine worn'),
(3,'ACC-005','B1','AVAILABLE','New'),
(4,'ACC-006','C1','AVAILABLE','Good'),
(4,'ACC-007','C1','MAINTENANCE','Torn cover'),
(5,'ACC-008','C2','AVAILABLE','Good');

INSERT INTO loan (loan_number, copy_id, member_id, issue_date, due_date, return_date, loan_status) VALUES
('LN-1001',1,1,'2026-11-15','2026-11-29',NULL,'ISSUED'),
('LN-1002',3,2,'2026-12-15','2026-12-29',NULL,'ISSUED'),
('LN-1003',2,1,'2026-11-01','2026-11-15','2026-11-14','RETURNED');

INSERT INTO reservation (book_id, member_id, reservation_date, expiry_date, reservation_status) VALUES
(2,3,'2026-12-18','2026-12-25','ACTIVE'),
(5,1,'2026-12-01','2026-12-08','CANCELLED');
