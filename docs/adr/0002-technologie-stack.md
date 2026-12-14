# ADR-0002: Technologie-Stack

- **Status:** akzeptiert

## Kontext
Das Template gibt den Stack vor. Agenten kennen vor allem ältere Versionen (z. B. Spring Boot 3) und schlagen veraltete Starter, APIs oder Downgrades vor.

## Entscheidung
- Backend: Java 25, Spring Boot 4, Gradle, Spring Data JPA, H2, Liquibase.
- Frontend: Vue 3 (Composition API) mit TypeScript, Vite.
- Tests: JUnit 5, ArchUnit, Vitest, Playwright.
- Versionen werden nicht herabgesetzt; bei Fehlern wird die API der aktuellen Version genutzt, nicht die Version gewechselt.
- Neue Abhängigkeiten nur mit eigenem ADR.

## Konsequenzen
- Vorschläge des Agenten zu Spring Boot 3 / `javax.*` sind zu prüfen und anzupassen.
