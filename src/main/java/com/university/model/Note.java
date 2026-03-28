package com.university.model;
import java.time.LocalDate;

public class Note {
	
    private int id;
    private int studentId;
    private int fachId;
    private double note;
    private LocalDate datum;
    private String studentName;
    private String fachName;

    // Konstruktor
    public Note(int studentId, int fachId, 
                double note, LocalDate datum) {
        this.studentId = studentId;
        this.fachId = fachId;
        this.note = note;
        this.datum = datum;
    }

    // Getter und Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getFachId() { return fachId; }
    public void setFachId(int fachId) { this.fachId = fachId; }

    public double getNote() { return note; }
    public void setNote(double note) { this.note = note; }

    public LocalDate getDatum() { return datum; }
    public void setDatum(LocalDate datum) { this.datum = datum; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getFachName() { return fachName; }
    public void setFachName(String fachName) { this.fachName = fachName; }

    @Override
    public String toString() {
        return fachName + ": " + note;
    }

}
