package com.university.dao;

import com.university.db.DatabaseConnection;
import com.university.model.Student;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
	
    // Student hinzufügen
    public boolean hinzufuegen(Student student) {
        String sql = "INSERT INTO student (vorname, nachname, email, matrikelnummer, einschreibedatum) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, student.getVorname());
            stmt.setString(2, student.getNachname());
            stmt.setString(3, student.getEmail());
            stmt.setString(4, student.getMatrikelnummer());
            stmt.setDate(5, Date.valueOf(student.getEinschreibedatum()));
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    // Alle Studenten abrufen
    public List<Student> alleStudenten() {
        List<Student> liste = new ArrayList<>();
        String sql = "SELECT * FROM student";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Student s = new Student(
                    rs.getString("vorname"),
                    rs.getString("nachname"),
                    rs.getString("email"),
                    rs.getString("matrikelnummer"),
                    rs.getDate("einschreibedatum").toLocalDate()
                );
                s.setId(rs.getInt("id"));
                liste.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
        return liste;
    }

    // Student aktualisieren
    public boolean aktualisieren(Student student) {
        String sql = "UPDATE student SET vorname=?, nachname=?, email=? WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, student.getVorname());
            stmt.setString(2, student.getNachname());
            stmt.setString(3, student.getEmail());
            stmt.setInt(4, student.getId());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    // Student löschen
    public boolean loeschen(int id) {
        String sql = "DELETE FROM student WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    // Notendurchschnitt eines Studenten
    public double durchschnitt(int studentId) {
        String sql = "SELECT AVG(note) FROM note WHERE student_id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
        return 0.0;
    }

}
