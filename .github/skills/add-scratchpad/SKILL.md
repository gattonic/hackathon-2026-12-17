---
name: add-scratchpad
description: Legt SCRATCHPAD.md an und pflegt sie — das Kontext-Gedächtnis des Projekts für wichtige Findings und Entscheidungen. Nutze diese Skill bei "Scratchpad", "festhalten", "notieren", "Entscheidung dokumentieren", "Finding sichern", "Stand sichern", außerdem unaufgefordert, sobald eine Entscheidung getroffen wurde, eine nicht offensichtliche Erkenntnis entstanden ist oder eine Session zu Ende geht.
---

Du pflegst `SCRATCHPAD.md` im Projekt-Root. Sie ist das Gedächtnis, das einen Kontextwechsel überlebt: Was hier nicht steht, ist in der nächsten Session verloren.

Die Datei ist kein Protokoll und keine Zusammenfassung des Gesprächs. Sie enthält **Entscheidungen und Findings** — jeweils in einer Zeile, die ein anderer Agent ohne Vorwissen versteht.

## Was hineingehört

- **Entscheidungen** mit Begründung — was gewählt wurde und warum, besonders wenn eine Alternative verworfen wurde.
- **Findings**, die Arbeit gekostet haben — Ursache eines Fehlers, tatsächliches Verhalten einer Schnittstelle, Fundstelle einer Regel, Randbedingung aus der Fachlichkeit.
- **Verworfene Ansätze** mit dem Grund. Verhindert, dass die nächste Session sie erneut probiert.
- **Offene Punkte** — Frage, Auswirkung, wer entscheidet.
- **Nächster Schritt** — genau einer, konkret genug zum Anfangen.

## Was nicht hineingehört

- Was im Code, in der README oder in der Git-Historie steht. Verweise stattdessen: `backend/.../CorsConfig.java:24`.
- Code-Blöcke, Logausgaben, Diffs. Nur Pfad, Zeile, und was daran wichtig ist.
- Erledigte Aufgaben, Fortschrittsberichte, Höflichkeitsfloskeln.
- Vermutungen ohne Kennzeichnung. Was du schließt, markierst du als `Annahme`.

## Form

Kurz und präzise. Eine Zeile pro Eintrag, höchstens zwei. Aussagesatz, kein Erzählton.

- Gut: `Vite weicht auf 5174 aus, wenn 5173 belegt ist → CORS-Origin in CorsConfig bricht. Origin dort ergänzen.`
- Schlecht: `Wir haben festgestellt, dass es beim Starten des Frontends unter Umständen zu Problemen kommen kann, wenn …`

Regeln:

- Jeder Eintrag hat eine **stabile ID** (`E-001` für Entscheidungen, `F-001` für Findings) und ein **Datum** im Format `YYYY-MM-DD`. IDs werden nie neu vergeben.
- **Nichts wird gelöscht.** Überholtes bekommt den Status `überholt` und einen Verweis auf den ablösenden Eintrag.
- Neues hängt hinten an.
- Die Datei bleibt unter ~150 Zeilen. Wird sie länger, fasse mehrere überholte Einträge zu einer Zeile zusammen — die geltenden Einträge bleiben unangetastet.

## Ablauf

1. `SCRATCHPAD.md` im Projekt-Root lesen. Existiert sie nicht, mit dem Aufbau unten anlegen.
2. Prüfen, was aus dem bisherigen Gesprächsverlauf noch fehlt.
3. Nur die betroffenen Abschnitte bearbeiten — die Datei nicht neu schreiben.
4. `Stand:` in der Kopfzeile auf das heutige Datum setzen.
5. Prüfen, ob `AGENTS.md` oder `.github/copilot-instructions.md` im Projekt-Root den Scratchpad-Abschnitt enthält. Fehlt er, ergänzen (siehe unten).
6. Im Chat in einem Satz melden, welche IDs dazugekommen oder geändert sind.

Frag nicht nach, ob du schreiben sollst. Ist ein Eintrag unsicher, schreib ihn mit `Annahme` statt ihn wegzulassen.

## Aufbau der Datei

```markdown
# Scratchpad

Kontext-Gedächtnis des Projekts. Kurzeinträge, die eine neue Session ohne Vorwissen versteht.
Stand: YYYY-MM-DD

## Projektkontext

Ein bis drei Sätze: Was wird gebaut, für wen, welches Ziel.

## Entscheidungen

| ID | Datum | Entscheidung | Begründung | Status |
|----|-------|--------------|------------|--------|
| E-001 | 2026-08-05 | … | … | gilt |

Status: `gilt` | `überholt durch E-00x`

## Findings

| ID | Datum | Finding | Fundstelle | Konsequenz |
|----|-------|---------|------------|------------|
| F-001 | 2026-08-05 | … | `pfad/datei.ts:42` | … |

## Verworfene Ansätze

- **Ansatz** — Grund des Verwerfens. (Datum)

## Offene Punkte

| # | Frage | Auswirkung | Adressat |
|---|-------|------------|----------|
| 1 | … | … | … |

## Nächster Schritt

Ein konkreter Satz.
```

Ein Abschnitt ohne Inhalt bleibt stehen und bekommt `— keine —`. Weglassen ist keine Option: Ein fehlender Abschnitt liest sich wie ein vergessener.

## Abschnitt für AGENTS.md/copilot-instructions.md

Fehlt er dort, füge ihn wörtlich ein:

```markdown
## Scratchpad

Lies zu Session-Beginn `SCRATCHPAD.md` im Projekt-Root, bevor du mit der Arbeit beginnst — sie enthält Entscheidungen und Findings vorheriger Sessions. Widerspricht dein Vorgehen einem Eintrag mit Status `gilt`, sprich das an, statt es stillschweigend zu übergehen.

Halte neue Entscheidungen und Findings dort fest, sobald sie entstehen — nicht erst am Ende. Form und Regeln stehen in der Skill `add-scratchpad`.
```
