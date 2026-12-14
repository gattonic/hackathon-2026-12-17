# ADR-0003: Schemaänderungen nur über Liquibase

- **Status:** akzeptiert

## Kontext
Das Datenbankschema soll nachvollziehbar und reproduzierbar sein. Hibernate kann Tabellen automatisch anlegen, was Schemafehler verdeckt.

## Entscheidung
- Gilt für alle Daten, die in der Datenbank liegen (ob der Spielstand dort liegt, entscheidet ein eigener ADR).
- Jede Schemaänderung ist ein neues Liquibase-Changeset unter `db/changelog/changes/`.
- Bestehende Changesets werden nicht geändert.
- `spring.jpa.hibernate.ddl-auto` bleibt `validate`.

## Konsequenzen
- Entity und Changeset müssen zusammenpassen, sonst startet die App nicht.
