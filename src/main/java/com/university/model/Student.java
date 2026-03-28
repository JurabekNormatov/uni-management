package com.university.model;
import java.time.LocalDate;

public class Student {

    private int id;
    private String vorname;
    private String nachname;
    private String email;
    private String matrikelnummer;
    private LocalDate einschreibedatum;

    // Konstruktor
    public Student(String vorname, String nachname, String email, 
                   String matrikelnummer, LocalDate einschreibedatum) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.email = email;
        this.matrikelnummer = matrikelnummer;
        this.einschreibedatum = einschreibedatum;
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

    public String getMatrikelnummer() { return matrikelnummer; }
    public void setMatrikelnummer(String matrikelnummer) { this.matrikelnummer = matrikelnummer; }

    public LocalDate getEinschreibedatum() { return einschreibedatum; }
    public void setEinschreibedatum(LocalDate einschreibedatum) { this.einschreibedatum = einschreibedatum; }

    @Override
    public String toString() {
        return vorname + " " + nachname + " (" + matrikelnummer + ")";
    }

}
