package com.elearning.repository;

import com.elearning.model.Instructor;
import com.elearning.service.DatabaseService;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InstructorRepo implements CrudRepository<Instructor> {
    private Connection connection = DatabaseService.getInstance().getConnection();

    @Override
    public void create(Instructor inst) {
        String sql = "INSERT OR IGNORE INTO instructors (id, name, email) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, inst.getId()); stmt.setString(2, inst.getName()); stmt.setString(3, inst.getEmail());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Instructor> readAll() {
        List<Instructor> list = new ArrayList<>();
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery("SELECT * FROM instructors")) {
            while (rs.next()) list.add(new Instructor(rs.getInt("id"), rs.getString("name"), rs.getString("email")));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void update(Instructor inst) {
        String sql = "UPDATE instructors SET name = ?, email = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, inst.getName()); stmt.setString(2, inst.getEmail()); stmt.setInt(3, inst.getId());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(int id) {
        try (PreparedStatement stmt = connection.prepareStatement("DELETE FROM instructors WHERE id = ?")) {
            stmt.setInt(1, id); stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}