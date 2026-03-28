package com.university.dao;

import com.university.db.DatabaseConnection;
import com.university.model.Fach;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class FachDAO {

    // Fach hinzufügen
    public boolean hinzufuegen(Fach fach) {
        String sql = "INSERT INTO fach (name, beschreibung, credits, professor_id) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, fach.getName());
            stmt.setString(2, fach.getBeschreibung());
            stmt.setInt(3, fach.getCredits());
            stmt.setInt(4, fach.getProfessorId());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    // Alle Fächer abrufen
    public List<Fach> alleFaecher() {
        List<Fach> liste = new ArrayList<>();
        String sql = "SELECT f.*, CONCAT(p.vorname, ' ', p.nachname) as professor_name " +
                "FROM fach f " +
                "LEFT JOIN professor p ON f.professor_id = p.id";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Fach f = new Fach(
                    rs.getString("name"),
                    rs.getString("beschreibung"),
                    rs.getInt("credits"),
                    rs.getInt("professor_id")
                );
                f.setId(rs.getInt("id"));
                f.setProfessorName(rs.getString("professor_name"));
                liste.add(f);
            }
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
        return liste;
    }

    // Fach aktualisieren
    public boolean aktualisieren(Fach fach) {
        String sql = "UPDATE fach SET name=?, beschreibung=?, credits=?, professor_id=? WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, fach.getName());
            stmt.setString(2, fach.getBeschreibung());
            stmt.setInt(3, fach.getCredits());
            stmt.setInt(4, fach.getProfessorId());
            stmt.setInt(5, fach.getId());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Fehler: " + e.getMessage());
            return false;
        }
    }

    // Fach löschen
    public boolean loeschen(int id) {
        String sql = "DELETE FROM fach WHERE id=?";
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
