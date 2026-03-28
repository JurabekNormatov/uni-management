package com.university.ui;

import com.university.dao.FachDAO;
import com.university.dao.NoteDAO;
import com.university.dao.StudentDAO;
import com.university.model.Fach;
import com.university.model.Note;
import com.university.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class NotenPanel extends JFrame{
	
    private NoteDAO noteDAO = new NoteDAO();
    private StudentDAO studentDAO = new StudentDAO();
    private FachDAO fachDAO = new FachDAO();
    private JTable tabelle;
    private DefaultTableModel tabellenModel;

    public NotenPanel() {
        setTitle("Noten Verwaltung");
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Tabelle
        String[] spalten = {"ID", "Student", "Fach", "Note", "Datum"};
        tabellenModel = new DefaultTableModel(spalten, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabelle = new JTable(tabellenModel);
        tabelle.setRowHeight(25);
        tabelle.setFont(new Font("Arial", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(tabelle);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton hinzufuegenBtn = new JButton("➕ Note hinzufügen");
        JButton loeschenBtn = new JButton("🗑️ Löschen");

        hinzufuegenBtn.addActionListener(e -> noteHinzufuegen());
        loeschenBtn.addActionListener(e -> noteLoeschen());

        buttonPanel.add(hinzufuegenBtn);
        buttonPanel.add(loeschenBtn);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        tabelleLaden();
    }

    private void tabelleLaden() {
        tabellenModel.setRowCount(0);
        List<Note> noten = noteDAO.alleNoten();
        for (Note n : noten) {
            tabellenModel.addRow(new Object[]{
                n.getId(), n.getStudentName(),
                n.getFachName(), n.getNote(), n.getDatum()
            });
        }
    }

    private void noteHinzufuegen() {
        // Student Dropdown
        List<Student> studenten = studentDAO.alleStudenten();
        JComboBox<Student> studentBox = new JComboBox<>();
        for (Student s : studenten) {
            studentBox.addItem(s);
        }

        // Fach Dropdown
        List<Fach> faecher = fachDAO.alleFaecher();
        JComboBox<Fach> fachBox = new JComboBox<>();
        for (Fach f : faecher) {
            fachBox.addItem(f);
        }

        // Note Dropdown (1.0 bis 5.0)
        JComboBox<Double> noteBox = new JComboBox<>();
        double[] noten = {1.0, 1.3, 1.7, 2.0, 2.3, 2.7, 3.0, 3.3, 3.7, 4.0, 5.0};
        for (double note : noten) {
            noteBox.addItem(note);
        }

        Object[] felder = {
            "Student:", studentBox,
            "Fach:", fachBox,
            "Note:", noteBox
        };

        int result = JOptionPane.showConfirmDialog(this, felder,
            "Note hinzufügen", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            Student gewaehlterStudent = (Student) studentBox.getSelectedItem();
            Fach gewaehltesFach = (Fach) fachBox.getSelectedItem();
            double gewaehlteNote = (Double) noteBox.getSelectedItem();

            Note n = new Note(
                gewaehlterStudent.getId(),
                gewaehltesFach.getId(),
                gewaehlteNote,
                LocalDate.now()
            );

            if (noteDAO.hinzufuegen(n)) {
                JOptionPane.showMessageDialog(this, "Note erfolgreich hinzugefügt!");
                tabelleLaden();
            }
        }
    }

    private void noteLoeschen() {
        int zeile = tabelle.getSelectedRow();
        if (zeile == -1) {
            JOptionPane.showMessageDialog(this, "Bitte eine Note auswählen!");
            return;
        }

        int id = (int) tabellenModel.getValueAt(zeile, 0);
        String info = tabellenModel.getValueAt(zeile, 1) + " - " +
                      tabellenModel.getValueAt(zeile, 2) + ": " +
                      tabellenModel.getValueAt(zeile, 3);

        int confirm = JOptionPane.showConfirmDialog(this,
            "Möchten Sie diese Note wirklich löschen?\n" + info,
            "Löschen bestätigen", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (noteDAO.loeschen(id)) {
                JOptionPane.showMessageDialog(this, "Note erfolgreich gelöscht!");
                tabelleLaden();
            }
        }
    }

}
