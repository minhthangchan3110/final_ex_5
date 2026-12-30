-- create database
DROP DATABASE IF EXISTS Test_EX5;
CREATE DATABASE Test_EX5;
USE Test_EX5;

-- create table: Projects 
DROP TABLE IF EXISTS 	Projects;
CREATE TABLE IF NOT EXISTS Projects ( 	
	id 		INT PRIMARY KEY AUTO_INCREMENT,
	name 	VARCHAR(100) NOT NULL
);

-- create table: Users
DROP TABLE IF EXISTS 	Users;
CREATE TABLE IF NOT EXISTS Users ( 	
	id 			INT AUTO_INCREMENT PRIMARY KEY,
    full_name	VARCHAR(100) NOT NULL,
    email 		VARCHAR(100) NOT NULL UNIQUE,
    password 	VARCHAR(100) NOT NULL,
    exp_in_year INT DEFAULT NULL,
    pro_skill 	VARCHAR(50) DEFAULT NULL,
    project_id 	INT DEFAULT NULL,
    role 		ENUM('ADMIN', 'MANAGER', 'EMPLOYEE') NOT NULL,
    FOREIGN KEY (project_id) REFERENCES Projects(id)
);


/*============================== INSERT DATABASE =======================================*/

-- -- Add data Admin
INSERT INTO Users 	(	full_name, 			email, 					password, 		role) 
VALUES
					(	'Admin VTI', 	'admin@vti.com.vn', 		'Admin123', 	'ADMIN'),
					(	'Super Admin', 	'superadmin@vti.com.vn',	'Super1234', 	'ADMIN');

-- Add data Manager
INSERT INTO Projects (name)	 
VALUES
					('AI Research'),
					('Banking App'),
					('E-Commerce Website'),
					('Mobile Calculator App'),
					('Social Media Platform'),
					('Inventory Management');


-- Add data MANAGERS
INSERT INTO Users 	(	full_name, 			email, 					password, 			exp_in_year, 		project_id, 	role) 
VALUES
					('Nguyễn Văn Hùng', 'hung.nguyen@vti.com.vn', 	'Hung1234', 			8, 					1, 			'MANAGER'),
					('Trần Thị Mai',	'mai.tran@vti.com.vn', 		'Mai12345', 			5, 					2, 			'MANAGER'),
					('Phạm Quang Huy',	'huy.pham@vti.com.vn', 		'HuyPass99', 			7, 					5, 			'MANAGER'),
					('Lê Hồng Sơn', 	'son.le@vti.com.vn', 		'Son88888', 			6, 					6, 			'MANAGER');
										 
-- Add data EMPLOYEES
INSERT INTO Users 	(full_name, 			email, 					password, 		pro_skill, 		project_id, 		role) 
VALUES
					('Nguyễn Thị Lan', 	'lan.nguyen@vti.com.vn',  'LanPass12', 			'Java',			 1, 		'EMPLOYEE'),
					('Đỗ Văn Khoa', 	'khoa.do@vti.com.vn', 	  'Khoa1234', 			'SQL', 			 1, 		'EMPLOYEE'),
					('Lê Thị Hạnh', 	'hanh.le@vti.com.vn', 	  'Hanh5678', 			'Tester', 		 2, 		'EMPLOYEE'),
					('Trương Minh Đức', 'duc.truong@vti.com.vn',  'Duc!9999', 			'Frontend', 	 3, 		'EMPLOYEE'),
					('Phạm Thị Như', 	'nhu.pham@vti.com.vn', 	  'Nhu12345',           'DevOps', 		 2, 		'EMPLOYEE'),
					('Ngô Hải Nam', 	'nam.ngo@vti.com.vn', 	  'Namsecure', 			'Java', 		 3, 		'EMPLOYEE');