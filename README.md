# Lager GUI – JavaFX Desktop Client

Desktop-Anwendung für das Lager Management System. Kommuniziert mit der [lager-api](https://github.com/JurabekNormatov/lager-api) über HTTP und stellt eine grafische Oberfläche zur Verwaltung von Produkten, Kategorien und Lieferanten bereit.

## Technologien

- Java 21
- JavaFX 21
- Gson (JSON-Parsing)
- Maven

## Voraussetzungen

- Java 21+
- Maven 3.8+
- [lager-api](https://github.com/JurabekNormatov/lager-api) läuft auf `http://localhost:8080`

## Schnellstart

**1. Repository klonen:**
```bash
git clone https://github.com/JurabekNormatov/lager-gui.git
cd lager-gui
```

**2. Zuerst lager-api starten** (siehe zugehöriges Projekt)

**3. GUI starten:**
```bash
mvn javafx:run
```

## Funktionen

- Produktverwaltung: Hinzufügen, Bearbeiten, Löschen
- Automatische Warnung bei niedrigem Bestand (rot markiert)
- Lagerwert-Berechnung in Echtzeit
- Kategorieverwaltung
- Lieferantenverwaltung
- API-Verbindungsstatus wird angezeigt (grün/rot)

## Screenshots

### Produktverwaltung
![Produkte](screenshots/produkte.png)

### Kategorieverwaltung
![Kategorien](screenshots/kategorien.png)

### Lieferantenverwaltung
![Lieferanten](screenshots/lieferanten.png)

## Projektstruktur
```
src/main/java/com/lager/gui/
├── MainApp.java        – Einstiegspunkt der Anwendung
├── model/              – Datenklassen (Produkt, Kategorie, Lieferant)
├── service/            – HTTP Client (GET, POST, PUT, DELETE)
└── view/               – JavaFX Oberflächen
```

## Zugehöriges Projekt

Das Spring Boot Backend, das diese GUI aufruft:  
[lager-api](https://github.com/JurabekNormatov/lager-api)

## Autor

**Jurabek Normatov** – Junior Java Backend Developer  
Berlin, Deutschland  
GitHub: [JurabekNormatov](https://github.com/JurabekNormatov)
