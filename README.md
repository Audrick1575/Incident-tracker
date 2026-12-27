\# Cloud-native Security Incident Tracker



Dieses Projekt ist ein MVP für einen Security Incident Tracker im Cloud-Native-Kontext. Die Anwendung dient dazu, IT-Sicherheitsvorfälle zu erfassen, zu klassifizieren und ihren Bearbeitungsstatus nachzuverfolgen. Dazu gibt es ein einfaches Dashboard mit Auswertungen.



Die App ist mit Java 21 und Spring Boot umgesetzt, läuft containerisiert über Docker und wird auf Render bereitgestellt. Build, Tests und Deployment laufen über GitHub Actions.



\## Funktionen



\- \*\*Vorfälle erfassen:\*\* Über ein Formular lassen sich Titel, Beschreibung, Kategorie und Schweregrad eines Vorfalls speichern. Die Eingaben werden serverseitig validiert.

\- \*\*Status verfolgen:\*\* Ein Vorfall startet als `OPEN`. Der Status kann dann kontrolliert auf `IN\_PROGRESS` bzw. `RESOLVED` geändert und bei Bedarf wieder geöffnet werden. Dabei wird `updatedAt` automatisch aktualisiert.

\- \*\*Dashboard:\*\* Zeigt die Gesamtzahl der Vorfälle, die Verteilung nach Status und Schweregrad sowie die zuletzt angelegten Einträge.



\## Tech Stack



\- Java 21, Spring Boot 4.2.1 (Spring Web, Thymeleaf, Spring Data JPA, Validation, Actuator)

\- PostgreSQL 16 lokal über Docker, PostgreSQL 17 in der Render-Cloud

\- Flyway für Datenbankmigrationen

\- JUnit 5 und Mockito für Tests

\- Docker und Docker Compose (Multi-Stage Dockerfile)

\- GitHub Actions für CI und automatisches Deployment

\- Render als Hosting-Plattform (Web Service + PostgreSQL)



\## Projektstruktur



\- `domain/` – Entität `Incident` sowie die Enums `Category`, `Severity` und `Status`

\- `repository/` – `IncidentRepository` auf Basis von Spring Data JPA

\- `service/` – `IncidentService` mit der Logik für Statusübergänge

\- `web/` – `IncidentController`, `DashboardController` und `IncidentForm`

\- `templates/` – Thymeleaf-Seiten mit Bootstrap 5

\- `src/main/resources/db/migration/` – Flyway-Migration `V1\_\_create\_incidents.sql`



\## Cloud-Native-Aspekte



\- \*\*Konfiguration:\*\* Die Datenbankverbindung und der Port werden über Umgebungsvariablen gesetzt (`SPRING\_DATASOURCE\_URL`, `SPRING\_DATASOURCE\_USERNAME`, `SPRING\_DATASOURCE\_PASSWORD`, `PORT`).

\- \*\*Backing Service:\*\* PostgreSQL läuft als separater Dienst, lokal per Docker Compose und in der Cloud über Render.

\- \*\*Build / Release / Run:\*\* Das Multi-Stage-Dockerfile baut die Anwendung und erzeugt ein schlankes Laufzeit-Image. Lokal und in der Cloud wird dasselbe Image-Konzept verwendet.

\- \*\*Port Binding:\*\* Der Server nutzt `${PORT:8080}`, sodass lokal Port 8080 und auf Render der vorgegebene Port funktioniert.

\- \*\*Logging:\*\* Die Anwendung schreibt ihre Logs auf `stdout`.

\- \*\*Dev/Prod Parity:\*\* Lokal wird ebenfalls PostgreSQL verwendet, konfiguriert über Umgebungsvariablen wie in der Cloud.

\- \*\*Migrationen:\*\* Flyway führt das Datenbankschema beim Start automatisch aus.



\## Lokal starten



Voraussetzungen: JDK 21 und Docker Desktop.



\### Mit Docker Compose (App + Datenbank)



```bash

docker compose up -d --build

