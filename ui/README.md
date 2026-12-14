# ui

Vue-3-Frontend (Vite), das auf der Startseite einen zufälligen Spruch aus dem Backend (`GET /sprueche`) anzeigt.

## Setup

```sh
npm install
```

## Entwicklung

Backend starten (`../backend`, `./gradlew bootRun`, Port 8080), dann:

```sh
npm run dev
```

Der Vite-Dev-Server leitet `/sprueche` per Proxy an `http://localhost:8080` weiter.

## Build

```sh
npm run build
```

## Tests & Lint

```sh
npm run test:unit
npx playwright install chromium   # nur beim ersten Mal
npm run test:e2e
npm run lint
```
