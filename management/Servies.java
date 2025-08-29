package management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Servies {
	
    public void addStudent(Student student) {
        String sql = "INSERT INTO students (name, dept, phone, address) VALUES (?, ?, ?, ?)";
        try (Connection conn = DB_connection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, student.getName());
            stmt.setString(2, student.getDept());
            stmt.setString(3, student.getPhone());
            stmt.setString(4, student.getAddress());
            stmt.executeUpdate();
            System.out.println("✅ Student added successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DB_connection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("dept"),
                        rs.getString("phone"),
                        rs.getString("address")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

   
    public void updateStudent(int id, String phone, String address) {
        String sql = "UPDATE students SET phone = ?, address = ? WHERE id = ?";
        try (Connection conn =DB_connection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, phone);
            stmt.setString(2, address);
            stmt.setInt(3, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("✅ Student updated.");
            else System.out.println("⚠ No student found with ID " + id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = DB_connection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("✅ Student deleted.");
            else System.out.println("⚠ No student found with ID " + id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
