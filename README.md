🎯 Quiz App (Java + MySQL)

A Java-based Quiz Application with MySQL database integration.
This console-driven app allows users to register, log in, attempt quizzes, and track scores.

🚀 Features

* 👤 User Registration & Login (unique usernames)
* ❓ Quiz Questions stored in MySQL database
* 📝 Multiple-choice quiz (4 options per question)
* 🏆 Score Tracking – each user’s score saved in DB
* 🔐 Input Validation and basic error handling

🛠️ Tech Stack

* Language: Java
* Database: MySQL
* Connectivity: JDBC
* Concepts Used: OOP, JDBC, Exception Handling, SQL

📂 Database Schema
CREATE DATABASE quizdb;
USE quizdb;

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    score INT DEFAULT 0
);

CREATE TABLE questions (
    question_id INT AUTO_INCREMENT PRIMARY KEY,
    question_text VARCHAR(255) NOT NULL,
    option_a VARCHAR(100),
    option_b VARCHAR(100),
    option_c VARCHAR(100),
    option_d VARCHAR(100),
    correct_option CHAR(1)
);

📖 How It Works

* User registers or logs in.
* App fetches questions from DB.
* User answers MCQs, and score is calculated.
* Final score is updated in users table.

🎯 Future Enhancements

✅ Hash passwords before storing.
✅ Add a GUI using JavaFX or a Web UI (Spring Boot + React).
✅ Add timed quizzes & difficulty levels.
✅ Store user’s quiz history.

📖 Learning Outcomes

Hands-on with Java JDBC & MySQL.

Implemented User Authentication + Score Tracking.

Practiced modular OOP design.
