# ADR-0001: Fragenkatalog als statische JSON-Datei

- **Status:** akzeptiert

## Kontext
Die Quizfragen werden vorab mit einem Agenten erzeugt und ändern sich zur Laufzeit nicht. Sie müssen gegen ein Schema geprüft werden, bevor die App sie nutzt.

## Entscheidung
- Der Fragenkatalog liegt als JSON-Datei unter `backend/src/main/resources/`.
- Die App lädt ihn einmal beim Start und hält ihn im Speicher (nur lesend).
- Fragen werden **nicht** in der Datenbank gespeichert, es gibt keine Liquibase-Changesets und keine JPA-Entities für Fragen.
- Ein JSON-Schema beschreibt das Format; jede Frage hat eine eindeutige ID.

## Konsequenzen
- Fragen ändern heißt Datei ändern und App neu starten.
- Spielstand-Daten referenzieren Fragen nur über ihre ID.
