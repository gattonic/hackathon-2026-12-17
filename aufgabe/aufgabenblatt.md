# Hackathon: Live-Quiz mit KI-Agenten

## Worum es geht

Ihr baut als Team eine **Quiz-App**, die mehrere Personen gleichzeitig spielen.
Das Quiz soll dabei lokal in mehreren Browserfenstern spielbar sein.

Spieler spielen in einer Quiz-Runde mehrere Fragen. Dabei haben sie unterschiedliche Antwortoptionen, aber nur eine einzige ist richtig.
Wer am Ende die meisten Fragen beantwortet hat gewinnt das Spiel.

**Wichtig:** Den Code schreibt ihr nicht direkt. Ihr nutzt den **Agent (GitHub Copilot)**. Eure Aufgabe ist, ihn zu führen: Ihr legt Prompts, Architektur und Regeln fest, und der Agent baut innerhalb dieser Leitplanken.



## Euer Startpunkt

Im Repository liegt ein lauffähiges Projekt:

| Was | Wo |
|---|---|
| Startanleitung (Backend, Frontend, Tests) | `README.md` |
| Spring-Boot-Backend mit einem Beispiel-Endpunkt | `backend/` |
| Vue/TypeScript-Frontend, das den Endpunkt aufruft | `ui/` |
| ArchUnit mit allgemeinen Architekturregeln, laufen mit `./gradlew test` | `backend/src/test/…/ArchitectureTest.java` |
| Playwright für End-to-End-Tests | `ui/e2e/` |
| Vier vorgegebene Architectural Decision Records (ADR) | `docs/adr/` |
| User Stories für den Kern | `aufgabe/stories.md` |
| Vorbereiteter Review-Agent | `.github/agents/` |

> Tipp: Bevor ihr beginnt, solltet ihr mit /init eine `.github/copilot-instructions.md` anlegen. Diese Datei gibt dem KI-Agenten dauerhaft Kontext zum Projekt, der über neue Kontexte erhalten bleibt. Des Weiteren eignet sich eine SCRATCHPAD.md gut, um Kernentscheidungen und Findings über eine Session hinaus zu erhalten. Nutzt für die Anlage die KI und weist in eurer AGENTS.md bzw. copilot-instructions.md darauf hin, die SCRATCHPAD.md zu laden. Ihr könnt auch unseren vorgefertigten Skill /add-scratchpad nutzen.

> Tipp: Zwischen den Teilaufgaben solltet ihr mittels /clear eine neue Session starten. Dadurch wird der Kontext geleert und das LLM zieht keine Schlüsse aus vorangegangenen Informationen.

## Spielregeln

1. **Leitplanken vor Code.** Bevor Fachcode entsteht, stehen eure Architektur, eure ADRs, das Design und mindestens eine eigene ArchUnit-Regel.
2. **Der Agent schreibt den Code.** Ihr dürft eingreifen, aber versucht zuerst, das Problem über bessere Anweisungen, Kontext oder Regeln zu lösen.
3. **Alle Tests sind grün.** Das gilt auch für die Architekturtests.
4. **Committet nach jedem grünen Schritt.** Git ist euer Rückgängig-Knopf, wenn der Agent sich verrennt.
5. **Alles ist erlaubt.** Wenn ihr eine gute Idee habt, setzt sie um.

---

## Aufgabe 1: Architektur und Leitplanken

Startet, indem ihr der KI beschreibt, was ihr haben wollt. Ihr solltet dabei stichpunktartig spezifizieren, was genau die Anwendung können soll. Ihr seid fachfremd, deswegen lasst die KI ruhig recherchieren. Ihr könnt sie auch auf die Stories verweisen (sie findet sie eh, wenn sie im Verzeichnis liegen).

Gebt an, dass Rückfragen an euch explizit gewollt sind, dann ist die Wahrscheinlichkeit größer, dass die KI nachfragt bei Unklarheiten.

Es lohnt sich auch das Architekturdesign einmal komplett spezifizieren zu lassen und diese in einem Markdown-File zu pflegen. Ihr könnt dieses File reviewen und ergänzen und die Spezifikation wird über den Kontext behalten.

1. Lasst den Agenten `aufgabe/stories.md` und die vorgegebenen ADRs unter `docs/adr/` lesen und überlegt gemeinsam, wie eure Anwendung aufgebaut sein soll. Lasst euch Alternativen nennen und entscheidet bewusst.
2. Haltet eure Entscheidungen in **mindestens 2 eigenen ADRs** unter `docs/adr/` fest (ab Nummer 0005). Auch dabei hilft euch der Agent.
   Mögliche Themen: Schichtung bzw. Modulstruktur, wo die Spiellogik liegt, wie die Browserfenster synchron bleiben (Polling, SSE, WebSocket), wo der Spielstand liegt (Datenbank oder Speicher), wie Spieler\*innen identifiziert werden (auch bei mehreren Fenstern im selben Browser).
3. Leitet aus einem ADR **mindestens 1 ArchUnit-Regel** ab. (Z.B. Schichtenarchitektur, Hexagonal-Architektur, etc.)
4. Ergänzt die **`AGENTS.md`/`copilot-instructions.md`**: Zweck der App, Architektur, Code-Konventionen, Verweise auf eure ADRs.
5. Schaut euch den vorbereiteten **Review-Agenten** unter `.github/agents/` an: Welche Tools darf er nutzen, welche nicht, und warum? Passt ihn bei Bedarf an, z. B. um weitere Prüfpunkte oder ein anderes Ausgabeformat.

**Fertig, wenn:** Die ADRs liegen vor, die eigene ArchUnit-Regel existiert, `./gradlew test` ist grün, und die AGENTS.md ist gefüllt.

> Tipp: Nutzt für das Design, ADRs und ArchUnit-Regeln den Agenten. Falls ihr eure Lösung validieren wollt, nutzt ein anderes Modell.

## Aufgabe 2: Quiz-Fragen Agent

1. Definiert ein **JSON-Schema** für Quizfragen, z. B. Frage, Antwortoptionen, richtige Antwort, Kategorie, dazu eine **eindeutige ID pro Frage**.
2. Baut einen **Quizfragen-Agenten** (Custom Agent), der nach einer Kategorie fragt und zu dieser Kategorie Fragen und Antworten im Format eures Schemas erzeugt. Als Vorlage für einen Agenten dient der vorbereitete Review-Agent unter `.github/agents/`.
3. Lasst ihn einen **Fragenkatalog mit mindestens 10 Fragen** zu Kategorien eurer Wahl erzeugen. Die Datei gehört nach `backend/src/main/resources/`, damit die App sie beim Start laden kann.

**Fertig, wenn:** Es existiert ein Fragenkatalog in validem JSON.

> Tipp: Bei strikten Ausgaben wie einem JSON lohnt es sich ein Skript/Test zur Validierung zu nutzen. Die Prüfung gegen das Schema macht dann das Skript/Test, nicht das Sprachmodell. Der Agent kann dann die Prüfung ausführen und reagiert auf das Ergebnis.

## Aufgabe 3: Das Quiz

Setzt die User Stories **US-1 bis US-6** aus `aufgabe/stories.md` um. Kurz gesagt: Eine Spielleitung eröffnet eine Runde, mindestens 3 Spieler\*innen treten bei, jede Person in einem **eigenen Browserfenster**. Die Spieler\*innen beantworten Frage für Frage, danach sehen alle die Rangliste.

So geht ihr pro Story vor:
1. Plant mit dem Agenten in einer `plan.md` (Scratchpad).
2. Lasst den Agenten **Tests aus den Akzeptanzkriterien** ableiten.
3. Lasst ihn dann implementieren, bis die Tests grün sind.
4. Committet, sobald alles grün ist.

**Review nach US-3 und nach US-6:**
1. Startet den Review-Agenten in einer **neuen Chat-Session**, damit er euren bisherigen Verlauf nicht kennt.
2. Er fragt nach dem Umfang: Beim ersten Review nehmt ihr **alles**, beim zweiten **seit `review-1`**.
3. Bewertet die Findings: Was ist berechtigt, was nicht?
4. Lasst die berechtigten beheben und committet.
5. Markiert den Stand mit einem Tag: `git tag review-1` bzw. `git tag review-2`.

**Fertig, wenn:** Alle Stories erfüllen ihre Definition of Done, Reviews sind gelaufen, und eine komplette Runde mit Spielleitung und 3 Spieler\*innen in eigenen Fenstern lässt sich durchspielen.

## Aufgabe 3: Erweiterungen

Sucht euch aus, was euch Spaß macht, zum Beispiel:

- **Agent testet selbst im Browser:** Mit den eingebauten Browser-Tools von VS Code spielt der Agent eine Runde mit Spielleitung und 3 Spieler\*innen in eigenen Tabs durch und behebt gefundene Fehler. Siehe unten.
- Countdown pro Frage, Bonus für schnelle Antworten, automatisches Auflösen, sobald alle geantwortet haben
- Weitere Fragetypen: Schätzfrage, Wahr/Falsch, Reihenfolge
- Joker, Teammodus
- Wiedereinstieg: Nach dem Neuladen der Seite bleibt man in der Runde
- Spielleitung spielt mit, ohne die richtige Antwort vorab zu sehen
- Antwortstatistik pro Frage
- Quiz-Editor mit Import und Export
- Eigene Ideen

**Regel:** Schreibt für jede Erweiterung mit dem Agenten eine eigene Story in `aufgabe/stories.md`. Vor jeder Erweiterung, die die Architektur berührt, kommt erst ein ADR bzw. eine Regel, dann baut der Agent.

### Agent im Browser: eingebaute Browser-Tools

VS Code bringt eigene Browser-Tools für den Agenten mit. Damit steuert der Agent selbst einen Browser: Er öffnet Seiten, klickt, tippt und liest den Seiteninhalt. Anders als bei den Playwright-Tests in `ui/e2e/` gibt es dafür kein vorab geschriebenes Skript.

1. Wechselt im Copilot-Chat in den **Agent-Modus** und prüft im Tools-Menü unter **Built-in → Integrated Browser**, dass die Browser-Tools (z. B. `openBrowserPage`, `readPage`, `clickElement`, etc.) aktiviert sind.
2. Startet Backend und Frontend (siehe `README.md`) und gebt dem Agenten einen Auftrag, z. B.: *„Öffne http://localhost:5173 und spiele eine Runde mit Spielleitung und 3 Spieler\*innen in eigenen Tabs durch. Berichte, was nicht funktioniert.“*
3. Haltet jeden gefundenen Fehler als Playwright-Test in `ui/e2e/` fest, bevor der Agent ihn behebt.

---

## Was am Ende vorliegen soll

- [ ] Quiz läuft mit Spielleitung und mindestens 3 Spieler\*innen in eigenen Browserfenstern
- [ ] `AGENTS.md`/`github-instructions.md` gefüllt
- [ ] ≥ 2 eigene ADRs, ≥ 1 eigene ArchUnit-Regel
- [ ] JSON-Schema und Quizfragen-Agent
- [ ] Reviews nach US-3 und US-6 durchgeführt
- [ ] Alle Tests grün

## Abschluss

Zeigt den anderen Teams:

1. **Eure App:** Was kann sie?
2. *Wie seid ihr an die Aufgabe herangegangen?*
3. **Eure Leitplanken:** Welche Regel, welcher ADR oder welche Anweisung hat den Agenten am meisten auf Kurs gehalten?
4. **Eure Learnings:** Wo hat der Agent überrascht, positiv wie negativ? Was nehmt ihr in euren Alltag mit?
