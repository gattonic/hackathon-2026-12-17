# Hackathon Skeleton – Spruch des Tages

Kleine Beispielanwendung: Das Frontend zeigt auf der Startseite einen zufälligen Kalenderspruch an, den es vom Backend (`GET /sprueche`) lädt.

| Verzeichnis | Technik |
| --- | --- |
| `backend/` | Spring Boot 4, Java 25, H2 (In-Memory), Liquibase |
| `ui/` | Vue 3, Vite, TypeScript |

## Voraussetzungen

- Java 25
- Node.js 22.18+ oder 24.12+

## Backend starten

```sh
cd backend
./gradlew bootRun
```

Läuft auf http://localhost:8080. Beim Start legt Liquibase die Tabelle `spruch` an und befüllt sie mit 10 Sprüchen.

- API: http://localhost:8080/sprueche
- H2-Konsole: http://localhost:8080/h2-console (JDBC-URL `jdbc:h2:mem:quiz`, User `sa`, ohne Passwort)

## Frontend starten

In einem zweiten Terminal:

```sh
cd ui
npm install
npm run dev
```

Läuft auf http://localhost:5173. Der Vite-Dev-Server leitet Anfragen an `/sprueche` an das Backend auf Port 8080 weiter, daher muss das Backend laufen.

## Tests

```sh
cd backend && ./gradlew test     # inkl. Architekturtest (ArchUnit)
cd ui && npm run test:unit
```

### End-to-End-Tests (Playwright)

Die E2E-Tests liegen in `ui/e2e/`. Playwright startet den Vite-Dev-Server selbst bzw. nutzt einen bereits laufenden. Das Backend startet es **nicht**: Tests, die das echte Backend aufrufen, brauchen ein laufendes Backend (siehe „Backend starten“).

Die Tests laufen in Chromium. Einmalig installieren:

```sh
cd ui
npx playwright install chromium
```

Tests ausführen:

```sh
cd ui
npm run test:e2e                              # alle Tests
npm run test:e2e -- e2e/spruch.spec.ts        # nur eine Datei
npm run test:e2e -- --ui                      # interaktiver UI-Modus
```

Lokal öffnen sich dabei Browserfenster. Schlägt ein Test fehl, öffnet Playwright einen HTML-Report im Browser; erneut anzeigen mit `npx playwright show-report`.
