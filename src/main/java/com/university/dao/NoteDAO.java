package com.university.dao;

import com.university.db.DatabaseConnection;
import com.university.model.Note;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NoteDAO {
	
    // Note hinzufügen
    public boolean hinzufuegen(Note note) {
        String sql = "INSERT INTO note (student_id, fach_id, note, datum) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, note.getStudentId());
            stmt.setInt(2, note.getFachId());
            stmt.setDouble(3, note.getNote());
            stmt.setDate(4, Date.valueOf(note.getDatum()));
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    // Alle Noten eines Studenten abrufen
    public List<Note> notenVonStudent(int studentId) {
        List<Note> liste = new ArrayList<>();
        String sql = "SELECT n.*, s.vorname, s.nachname, f.name as fach_name " +
                     "FROM note n " +
                     "JOIN student s ON n.student_id = s.id " +
                     "JOIN fach f ON n.fach_id = f.id " +
                     "WHERE n.student_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Note n = new Note(
                    rs.getInt("student_id"),
                    rs.getInt("fach_id"),
                    rs.getDouble("note"),
                    rs.getDate("datum").toLocalDate()
                );
                n.setId(rs.getInt("id"));
                n.setStudentName(rs.getString("vorname") + " " + rs.getString("nachname"));
                n.setFachName(rs.getString("fach_name"));
                liste.add(n);
            }
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
        return liste;
    }

    // Alle Noten abrufen
    public List<Note> alleNoten() {
        List<Note> liste = new ArrayList<>();
        String sql = "SELECT n.*, CONCAT(s.vorname, ' ', s.nachname) as student_name, " +
                     "f.name as fach_name " +
                     "FROM note n " +
                     "JOIN student s ON n.student_id = s.id " +
                     "JOIN fach f ON n.fach_id = f.id";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Note n = new Note(
                    rs.getInt("student_id"),
                    rs.getInt("fach_id"),
                    rs.getDouble("note"),
                    rs.getDate("datum").toLocalDate()
                );
                n.setId(rs.getInt("id"));
                n.setStudentName(rs.getString("student_name"));
                n.setFachName(rs.getString("fach_name"));
                liste.add(n);
            }
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
        return liste;
    }

    // Note löschen
    public boolean loeschen(int id) {
        String sql = "DELETE FROM note WHERE id=?";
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

}
