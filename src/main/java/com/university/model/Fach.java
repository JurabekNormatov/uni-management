package com.university.model;

public class Fach {
	
    private int id;
    private String name;
    private String beschreibung;
    private int credits;
    private int professorId;
    private String professorName;

    // Konstruktor
    public Fach(String name, String beschreibung, 
                int credits, int professorId) {
        this.name = name;
        this.beschreibung = beschreibung;
        this.credits = credits;
        this.professorId = professorId;
    }

    // Getter und Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBeschreibung() { return beschreibung; }
    public void setBeschreibung(String beschreibung) { this.beschreibung = beschreibung; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public int getProfessorId() { return professorId; }
    public void setProfessorId(int professorId) { this.professorId = professorId; }

    public String getProfessorName() { return professorName; }
    public void setProfessorName(String professorName) { this.professorName = professorName; }

    @Override
    public String toString() {
        return name + " (" + credits + " Credits)";
    }

}
