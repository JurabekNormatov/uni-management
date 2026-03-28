package com.university.dao;

import com.university.db.DatabaseConnection;
import com.university.model.Professor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {
	
    // Professor hinzufügen
    public boolean hinzufuegen(Professor professor) {
        String sql = "INSERT INTO professor (vorname, nachname, email, fachbereich) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, professor.getVorname());
            stmt.setString(2, professor.getNachname());
            stmt.setString(3, professor.getEmail());
            stmt.setString(4, professor.getFachbereich());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    // Alle Professoren abrufen
    public List<Professor> alleProfessoren() {
        List<Professor> liste = new ArrayList<>();
        String sql = "SELECT * FROM professor";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Professor p = new Professor(
                    rs.getString("vorname"),
                    rs.getString("nachname"),
                    rs.getString("email"),
                    rs.getString("fachbereich")
                );
                p.setId(rs.getInt("id"));
                liste.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
        return liste;
    }

    // Professor aktualisieren
    public boolean aktualisieren(Professor professor) {
        String sql = "UPDATE professor SET vorname=?, nachname=?, email=?, fachbereich=? WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, professor.getVorname());
            stmt.setString(2, professor.getNachname());
            stmt.setString(3, professor.getEmail());
            stmt.setString(4, professor.getFachbereich());
            stmt.setInt(5, professor.getId());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    // Professor löschen
    public boolean loeschen(int id) {
        String sql = "DELETE FROM professor WHERE id=?";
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
