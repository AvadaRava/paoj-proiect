package com.elearning.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseService {
    private static DatabaseService instance;
    private Connection connection;
    private final String URL = "jdbc:sqlite:elearning.db";

    private DatabaseService() {
        try {
            connection = DriverManager.getConnection(URL);
            createTables();
        } catch (SQLException e) {
            System.out.println("Eroare DB: " + e.getMessage());
        }
    }

    public static DatabaseService getInstance() {
        if (instance == null) { instance = new DatabaseService(); }
        return instance;
    }

    public Connection getConnection() { return connection; }

    private void createTables() {
        String sqlStudents = "CREATE TABLE IF NOT EXISTS students (id INTEGER PRIMARY KEY, name TEXT, email TEXT);";
        String sqlInstructors = "CREATE TABLE IF NOT EXISTS instructors (id INTEGER PRIMARY KEY, name TEXT, email TEXT);";
        String sqlCourses = "CREATE TABLE IF NOT EXISTS courses (id INTEGER PRIMARY KEY, title TEXT, instructor_id INTEGER);";
        String sqlQuizzes = "CREATE TABLE IF NOT EXISTS quizzes (id INTEGER PRIMARY KEY, title TEXT);";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sqlStudents);
            stmt.execute(sqlInstructors);
            stmt.execute(sqlCourses);
            stmt.execute(sqlQuizzes);
        } catch (SQLException e) {
            System.out.println("Eroare creare tabele: " + e.getMessage());
        }
    }
}