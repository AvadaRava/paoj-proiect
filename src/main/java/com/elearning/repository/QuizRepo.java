package com.elearning.repository;

import com.elearning.model.Quiz;
import com.elearning.service.DatabaseService;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizRepo implements CrudRepository<Quiz> {
    private Connection connection = DatabaseService.getInstance().getConnection();

    @Override
    public void create(Quiz quiz) {
        try (PreparedStatement stmt = connection.prepareStatement("INSERT OR IGNORE INTO quizzes (id, title) VALUES (?, ?)")) {
            stmt.setInt(1, quiz.getId()); stmt.setString(2, quiz.getTitle()); stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Quiz> readAll() {
        List<Quiz> list = new ArrayList<>();
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery("SELECT * FROM quizzes")) {
            while (rs.next()) list.add(new Quiz(rs.getInt("id"), rs.getString("title")));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void update(Quiz quiz) {
    }

    @Override
    public void delete(int id) {
        try (PreparedStatement stmt = connection.prepareStatement("DELETE FROM quizzes WHERE id = ?")) {
            stmt.setInt(1, id); stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}