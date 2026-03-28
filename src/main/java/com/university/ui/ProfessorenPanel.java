package com.university.ui;

import com.university.dao.ProfessorDAO;
import com.university.model.Professor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProfessorenPanel extends JFrame{
	
    private ProfessorDAO professorDAO = new ProfessorDAO();
    private JTable tabelle;
    private DefaultTableModel tabellenModel;

    public ProfessorenPanel() {
        setTitle("Professoren Verwaltung");
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Tabelle
        String[] spalten = {"ID", "Vorname", "Nachname", "Email", "Fachbereich"};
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

        hinzufuegenBtn.addActionListener(e -> professorHinzufuegen());
        bearbeitenBtn.addActionListener(e -> professorBearbeiten());
        loeschenBtn.addActionListener(e -> professorLoeschen());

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
        List<Professor> professoren = professorDAO.alleProfessoren();
        for (Professor p : professoren) {
            tabellenModel.addRow(new Object[]{
                p.getId(), p.getVorname(), p.getNachname(),
                p.getEmail(), p.getFachbereich()
            });
        }
    }

    private void professorHinzufuegen() {
        JTextField vorname = new JTextField();
        JTextField nachname = new JTextField();
        JTextField email = new JTextField();
        JTextField fachbereich = new JTextField();

        Object[] felder = {
            "Vorname:", vorname,
            "Nachname:", nachname,
            "Email:", email,
            "Fachbereich:", fachbereich
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Professor hinzufügen", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Professor p = new Professor(
                vorname.getText(), nachname.getText(),
                email.getText(), fachbereich.getText()
            );
            if (professorDAO.hinzufuegen(p)) {
                JOptionPane.showMessageDialog(this, "Professor erfolgreich hinzugefügt!");
                tabelleLaden();
            }
        }
    }

    private void professorBearbeiten() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte einen Professor auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        JTextField vorname = new JTextField(tabellenModel.getValueAt(zeile, 1).toString());
        JTextField nachname = new JTextField(tabellenModel.getValueAt(zeile, 2).toString());
        JTextField email = new JTextField(tabellenModel.getValueAt(zeile, 3).toString());
        JTextField fachbereich = new JTextField(tabellenModel.getValueAt(zeile, 4).toString());

        Object[] felder = {
            "Vorname:", vorname,
            "Nachname:", nachname,
            "Email:", email,
            "Fachbereich:", fachbereich
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Professor bearbeiten", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Professor p = new Professor(
                vorname.getText(), nachname.getText(),
                email.getText(), fachbereich.getText()
            );
            p.setId(id);
            if (professorDAO.aktualisieren(p)) {
                JOptionPane.showMessageDialog(this, "Professor erfolgreich aktualisiert!");
                tabelleLaden();
            }
        }
    }

    private void professorLoeschen() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte einen Professor auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        String name = tabellenModel.getValueAt(zeile, 1) + " " + tabellenModel.getValueAt(zeile, 2);

        int confirm = JOptionPane.showConfirmDialog(this,
            "Möchten Sie Prof. " + name + " wirklich löschen?",
            "Löschen bestätigen", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (professorDAO.loeschen(id)) {
                JOptionPane.showMessageDialog(this, "Professor erfolgreich gelöscht!");
                tabelleLaden();
            }
        }
    }


}
