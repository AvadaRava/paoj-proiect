package com.elearning.repository;

import com.elearning.model.Student;
import com.elearning.service.DatabaseService;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepo implements CrudRepository<Student> {
    private Connection connection = DatabaseService.getInstance().getConnection();

    @Override
    public void create(Student student) {
        String sql = "INSERT OR IGNORE INTO students (id, name, email) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, student.getId()); stmt.setString(2, student.getName()); stmt.setString(3, student.getEmail());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Student> readAll() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("email")));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void update(Student student) {
        String sql = "UPDATE students SET name = ?, email = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, student.getName()); stmt.setString(2, student.getEmail()); stmt.setInt(3, student.getId());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id); stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}