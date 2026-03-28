package com.university.model;

public class Professor {
	
    private int id;
    private String vorname;
    private String nachname;
    private String email;
    private String fachbereich;

    // Konstruktor
    public Professor(String vorname, String nachname, 
                     String email, String fachbereich) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.email = email;
        this.fachbereich = fachbereich;
    }

    // Getter und Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getVorname() { return vorname; }
    public void setVorname(String vorname) { this.vorname = vorname; }

    public String getNachname() { return nachname; }
    public void setNachname(String nachname) { this.nachname = nachname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFachbereich() { return fachbereich; }
    public void setFachbereich(String fachbereich) { this.fachbereich = fachbereich; }

    @Override
    public String toString() {
        return "Prof. " + vorname + " " + nachname + " (" + fachbereich + ")";
    }

}
