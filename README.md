# Uni Management System

Desktop-Anwendung zur Verwaltung von Universitätsdaten.
Eigenprojekt um Java, Swing und MySQL zu üben.

![Home](screenshots/home.png)

## Tech Stack

- Java 23
- Java Swing
- MySQL
- JDBC
- Maven

## Features

- Studenten verwalten (hinzufügen, bearbeiten, löschen)
- Professoren verwalten
- Fächer mit Credits und zugewiesenem Professor
- Noten erfassen und Durchschnitt berechnen

## Screenshots

![Studenten](screenshots/studenten.png)
![Professoren](screenshots/professoren.png)
![Faecher](screenshots/faecher.png)
![Noten](screenshots/noten.png)

## Setup

### Voraussetzungen
- Java 23
- MySQL
- Maven

### Datenbank einrichten
```sql
CREATE DATABASE uni_management;
```

### Umgebungsvariablen setzen
```bash
export DB_URL=jdbc:mysql://127.0.0.1:3306/uni_management
export DB_USERNAME=root
export DB_PASSWORD=dein_passwort
```

### Starten
```bash
mvn exec:java -Dexec.mainClass="com.university.ui.MainFrame"
```

## Projektstruktur
```
src/main/java/com/university/
├── db/      # Datenbankverbindung
├── model/   # Datenmodelle
├── dao/     # Datenbankzugriff
└── ui/      # Swing Oberflaeche
```

## Autor

Jurabek Normatov - Junior Java Developer - Berlin  
GitHub: github.com/JurabekNormatov
