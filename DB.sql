CREATE DATABASE db_degree_management;

USE db_degree_management;

CREATE TABLE degrees(
                        degree_id INT PRIMARY KEY AUTO_INCREMENT,
                        degree_name VARCHAR(150) NOT NULL ,
                        emp_id VARCHAR(15) NOT NULL ,
                        degree_date DATETIME NOT NULL ,
                        school_name VARCHAR(100) NOT NULL ,
                        degree_year INT NOT NULL ,
                        degree_classification VARCHAR(20) NOT NULL
);

DELIMITER //
CREATE PROCEDURE FindAll()
BEGIN
SELECT * FROM degrees;
end //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE AddDegree(
    IN new_degree_name VARCHAR(150),
    IN new_emp_id VARCHAR(15),
    IN new_degree_date DATETIME,
    IN new_school_name VARCHAR(100),
    IN new_degree_year INT,
    IN new_degree_classification VARCHAR(20)
)
BEGIN
INSERT INTO degrees(degree_name, emp_id, degree_date, school_name, degree_year, degree_classification)
    VALUE (new_degree_name, new_emp_id, new_degree_date, new_school_name, new_degree_year, new_degree_classification);
end //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE FindInforByemp_id(
    IN in_emp_id VARCHAR(15)
)
BEGIN
SELECT * FROM degrees WHERE emp_id = in_emp_id;
end //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE UpdateInfor(
    IN update_degree_id INT,
    IN update_degree_name VARCHAR(150),
    IN update_emp_id VARCHAR(15),
    IN update_degree_date DATETIME,
    IN update_school_name VARCHAR(100),
    IN update_degree_year INT,
    IN update_degree_classification VARCHAR(20)
)
BEGIN
UPDATE degrees SET degree_name = update_degree_name,
                   emp_id = update_emp_id,
                   degree_date = update_degree_date,
                   school_name = update_school_name,
                   degree_year = update_degree_year,
                   degree_classification = update_degree_classification
WHERE degree_id = update_degree_id;
end //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE DeleteInfor(
    IN delete_degree_id INT
)
BEGIN
DELETE FROM degrees WHERE degree_id = delete_degree_id;
end //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE FindInforByName(
    IN find_degree_name VARCHAR(150)
)
BEGIN
SELECT * FROM degrees WHERE degree_name LIKE CONCAT('%', find_degree_name, '%');
end //
DELIMITER ;