CREATE DATABASE library;
USE library;

CREATE TABLE library_data (
    id INT AUTO_INCREMENT PRIMARY KEY,
    -- Book Details
    book_title VARCHAR(150) NOT NULL,
    author VARCHAR(100),
    publisher VARCHAR(100),
    
    -- Member Details
    member_name VARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(15));
show tables;
SELECT*FROM library_data;



