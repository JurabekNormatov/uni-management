package com.university.ui;

import com.university.dao.FachDAO;
import com.university.dao.ProfessorDAO;
import com.university.model.Fach;
import com.university.model.Professor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FaecherPanel extends JFrame{
	
    private FachDAO fachDAO = new FachDAO();
    private ProfessorDAO professorDAO = new ProfessorDAO();
    private JTable tabelle;
    private DefaultTableModel tabellenModel;

    public FaecherPanel() {
        setTitle("Fächer Verwaltung");
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Tabelle
        String[] spalten = {"ID", "Name", "Beschreibung", "Credits", "Professor"};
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

        hinzufuegenBtn.addActionListener(e -> fachHinzufuegen());
        bearbeitenBtn.addActionListener(e -> fachBearbeiten());
        loeschenBtn.addActionListener(e -> fachLoeschen());

        buttonPanel.add(hinzufuegenBtn);
        buttonPanel.add(bearbeitenBtn);
        buttonPanel.add(loeschenBtn);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        tabelleLaden();
    }

    private void tabelleLaden() {
        tabellenModel.setRowCount(0);
        List<Fach> faecher = fachDAO.alleFaecher();
        for (Fach f : faecher) {
            tabellenModel.addRow(new Object[]{
                f.getId(), f.getName(), f.getBeschreibung(),
                f.getCredits(), f.getProfessorName()
            });
        }
    }

    private void fachHinzufuegen() {
        JTextField name = new JTextField();
        JTextField beschreibung = new JTextField();
        JTextField credits = new JTextField();

        // Professor Dropdown
        List<Professor> professoren = professorDAO.alleProfessoren();
        JComboBox<Professor> professorBox = new JComboBox<>();
        for (Professor p : professoren) {
            professorBox.addItem(p);
        }

        Object[] felder = {
            "Name:", name,
            "Beschreibung:", beschreibung,
            "Credits:", credits,
            "Professor:", professorBox
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Fach hinzufügen", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Professor gewaehlterProfessor = (Professor) professorBox.getSelectedItem();
            Fach f = new Fach(
                name.getText(),
                beschreibung.getText(),
                Integer.parseInt(credits.getText()),
                gewaehlterProfessor.getId()
            );
            if (fachDAO.hinzufuegen(f)) {
                JOptionPane.showMessageDialog(this, "Fach erfolgreich hinzugefügt!");
                tabelleLaden();
            }
        }
    }

    private void fachBearbeiten() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte ein Fach auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        JTextField name = new JTextField(tabellenModel.getValueAt(zeile, 1).toString());
        JTextField beschreibung = new JTextField(tabellenModel.getValueAt(zeile, 2).toString());
        JTextField credits = new JTextField(tabellenModel.getValueAt(zeile, 3).toString());

        List<Professor> professoren = professorDAO.alleProfessoren();
        JComboBox<Professor> professorBox = new JComboBox<>();
        for (Professor p : professoren) {
            professorBox.addItem(p);
        }

        Object[] felder = {
            "Name:", name,
            "Beschreibung:", beschreibung,
            "Credits:", credits,
            "Professor:", professorBox
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Fach bearbeiten", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Professor gewaehlterProfessor = (Professor) professorBox.getSelectedItem();
            Fach f = new Fach(
                name.getText(),
                beschreibung.getText(),
                Integer.parseInt(credits.getText()),
                gewaehlterProfessor.getId()
            );
            f.setId(id);
            if (fachDAO.aktualisieren(f)) {
                JOptionPane.showMessageDialog(this, "Fach erfolgreich aktualisiert!");
                tabelleLaden();
            }
        }
    }

    private void fachLoeschen() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte ein Fach auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        String name = tabellenModel.getValueAt(zeile, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
            "Möchten Sie " + name + " wirklich löschen?",
            "Löschen bestätigen", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (fachDAO.loeschen(id)) {
                JOptionPane.showMessageDialog(this, "Fach erfolgreich gelöscht!");
                tabelleLaden();
            }
        }
    }

}
