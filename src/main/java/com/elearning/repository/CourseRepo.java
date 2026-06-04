package com.elearning.repository;

import com.elearning.model.Course;
import com.elearning.model.Instructor;
import com.elearning.service.DatabaseService;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseRepo implements CrudRepository<Course> {
    private Connection connection = DatabaseService.getInstance().getConnection();

    @Override
    public void create(Course course) {
        try (PreparedStatement stmt = connection.prepareStatement("INSERT OR IGNORE INTO courses (id, title, instructor_id) VALUES (?, ?, ?)")) {
            stmt.setInt(1, course.getId()); stmt.setString(2, course.getTitle()); stmt.setInt(3, course.getInstructor().getId());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Course> readAll() {
        List<Course> list = new ArrayList<>();
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery("SELECT * FROM courses")) {
            while (rs.next()) {
                Instructor placeholder = new Instructor(rs.getInt("instructor_id"), "Necunoscut", "N/A");
                list.add(new Course(rs.getInt("id"), rs.getString("title"), placeholder));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void update(Course course) { /*...*/ }

    @Override
    public void delete(int id) {
        try (PreparedStatement stmt = connection.prepareStatement("DELETE FROM courses WHERE id = ?")) {
            stmt.setInt(1, id); stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}