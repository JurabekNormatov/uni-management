package com.university.ui;

import com.university.dao.StudentDAO;
import com.university.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class StudentenPanel extends JFrame{
	
    private StudentDAO studentDAO = new StudentDAO();
    private JTable tabelle;
    private DefaultTableModel tabellenModel;

    public StudentenPanel() {
        setTitle("Studenten Verwaltung");
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Tabelle
        String[] spalten = {"ID", "Vorname", "Nachname", "Email", "Matrikelnummer", "Einschreibedatum"};
        tabellenModel = new DefaultTableModel(spalten, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabelle = new JTable(tabellenModel);
        tabelle.setRowHeight(25);
        tabelle.setFont(new Font("Arial", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(tabelle);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton hinzufuegenBtn = new JButton("➕ Hinzufügen");
        JButton bearbeitenBtn = new JButton("✏️ Bearbeiten");
        JButton loeschenBtn = new JButton("🗑️ Löschen");
        JButton durchschnittBtn = new JButton("📊 Durchschnitt");

        hinzufuegenBtn.addActionListener(e -> studentHinzufuegen());
        bearbeitenBtn.addActionListener(e -> studentBearbeiten());
        loeschenBtn.addActionListener(e -> studentLoeschen());
        durchschnittBtn.addActionListener(e -> durchschnittAnzeigen());

        buttonPanel.add(hinzufuegenBtn);
        buttonPanel.add(bearbeitenBtn);
        buttonPanel.add(loeschenBtn);
        buttonPanel.add(durchschnittBtn);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        tabelleLaden();
    }

    private void tabelleLaden() {
        tabellenModel.setRowCount(0);
        List<Student> studenten = studentDAO.alleStudenten();
        for (Student s : studenten) {
            tabellenModel.addRow(new Object[]{
                s.getId(), s.getVorname(), s.getNachname(),
                s.getEmail(), s.getMatrikelnummer(), s.getEinschreibedatum()
            });
        }
    }

    private void studentHinzufuegen() {
        JTextField vorname = new JTextField();
        JTextField nachname = new JTextField();
        JTextField email = new JTextField();
        JTextField matrikel = new JTextField();

        Object[] felder = {
            "Vorname:", vorname,
            "Nachname:", nachname,
            "Email:", email,
            "Matrikelnummer:", matrikel
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Student hinzufügen", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Student s = new Student(
                vorname.getText(), nachname.getText(),
                email.getText(), matrikel.getText(), LocalDate.now()
            );
            if (studentDAO.hinzufuegen(s)) {
                JOptionPane.showMessageDialog(this, "Student erfolgreich hinzugefügt!");
                tabelleLaden();
            }
        }
    }

    private void studentBearbeiten() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte einen Studenten auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        JTextField vorname = new JTextField(tabellenModel.getValueAt(zeile, 1).toString());
        JTextField nachname = new JTextField(tabellenModel.getValueAt(zeile, 2).toString());
        JTextField email = new JTextField(tabellenModel.getValueAt(zeile, 3).toString());

        Object[] felder = {
            "Vorname:", vorname,
            "Nachname:", nachname,
            "Email:", email
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Student bearbeiten", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Student s = new Student(
                vorname.getText(), nachname.getText(),
                email.getText(), "", LocalDate.now()
            );
            s.setId(id);
            if (studentDAO.aktualisieren(s)) {
                JOptionPane.showMessageDialog(this, "Student erfolgreich aktualisiert!");
                tabelleLaden();
            }
        }
    }

    private void studentLoeschen() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte einen Studenten auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        String name = tabellenModel.getValueAt(zeile, 1) + " " + tabellenModel.getValueAt(zeile, 2);

        int confirm = JOptionPane.showConfirmDialog(this,
            "Möchten Sie " + name + " wirklich löschen?",
            "Löschen bestätigen", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (studentDAO.loeschen(id)) {
                JOptionPane.showMessageDialog(this, "Student erfolgreich gelöscht!");
                tabelleLaden();
            }
        }
    }

    private void durchschnittAnzeigen() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte einen Studenten auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        String name = tabellenModel.getValueAt(zeile, 1) + " " + tabellenModel.getValueAt(zeile, 2);
        double durchschnitt = studentDAO.durchschnitt(id);

        if (durchschnitt == 0.0) {
            JOptionPane.showMessageDialog(this, name + " hat noch keine Noten!");
        } else {
            JOptionPane.showMessageDialog(this,
                name + "\nNotendurchschnitt: " + String.format("%.2f", durchschnitt));
        }
    }

}
