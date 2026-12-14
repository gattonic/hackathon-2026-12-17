# User Stories: Live-Quiz (Kern)

Rollen:
- **Spielleitung:** eröffnet und steuert eine Runde. Nur die Spielleitung kann Fragen freigeben, auflösen und die Runde beenden. Sie spielt nicht mit und erscheint nicht in der Rangliste.
- **Spieler\*in:** tritt einer Runde bei und beantwortet Fragen

Jede Person spielt in einem eigenen Browserfenster.

**Fragenkatalog:** Es gibt genau einen Fragenkatalog mit Fragen aus unterschiedlichen Kategorien. Jede Frage kann in einer Runde drankommen. Jede Frage hat mehrere Antwortoptionen, von denen genau eine richtig ist.

Zustände einer Runde: **eröffnet → gestartet → beendet**
- **eröffnet:** Die Spielleitung hat die Runde angelegt, Spieler\*innen können beitreten.
- **gestartet:** Die erste Frage ist freigegeben. Ab jetzt kann niemand mehr beitreten.
- **beendet:** Die Spielleitung hat die Runde nach der letzten Frage beendet.

Ablauf pro Frage: **freigegeben → aufgelöst**. Die nächste Frage kann erst freigegeben werden, wenn die aktuelle aufgelöst ist. Die Runde kann erst beendet werden, wenn die letzte Frage aufgelöst ist.

**Definition of Done (für alle Stories):**
- Fachliche Akzeptanzkriterien sind als automatisierte Tests im Backend umgesetzt
- Kriterien, die nur die Oberfläche betreffen, dürfen manuell geprüft werden (Kür: automatisiert mit Playwright)
- Alle Tests sind grün, auch die Architekturtests
- Nach US-3 und US-6 ist ein Review mit dem Review-Agenten durchgeführt

---

## US-1: Runde eröffnen

**Als** Spielleitung **möchte ich** eine Runde eröffnen, **damit** andere beitreten können.

- **Gegeben** ein Fragenkatalog, **wenn** die Spielleitung eine Runde mit einer bestimmten Anzahl an Fragen eröffnet, **dann** wird eine Runde mit einem eindeutigen Beitrittscode angelegt.
- **Gegeben** eine Anzahl kleiner als 1 oder größer als die Zahl der Fragen im Katalog, **wenn** die Spielleitung eine Runde eröffnen will, **dann** erhält sie eine Fehlermeldung.
- Die Fragen einer Runde werden zufällig aus dem Katalog gewählt. Keine Frage kommt in einer Runde zweimal vor.
- **Gegeben** zwei eröffnete Runden, **dann** sind ihre Teilnehmenden voneinander getrennt.
- **Gegeben** eine eröffnete Runde, **wenn** Spieler\*innen beitreten, **dann** sieht die Spielleitung die Liste der Beigetretenen, ohne die Seite neu zu laden.

## US-2: Einer Runde beitreten

**Als** Spieler\*in **möchte ich** einer Runde mit Code und Namen beitreten, **damit** ich mitspielen kann.

- **Gegeben** eine eröffnete Runde, **wenn** ich den gültigen Code und einen Namen eingebe, **dann** bin ich beigetreten und sehe einen Wartebildschirm.
- **Gegeben** ein Name ist in der Runde bereits vergeben (ohne Beachtung der Groß- und Kleinschreibung) oder leer, **wenn** ich ihn eingebe, **dann** erhalte ich eine Fehlermeldung.
- **Gegeben** ein ungültiger Code oder eine bereits gestartete Runde, **wenn** ich beitreten will, **dann** erhalte ich eine Fehlermeldung.
- **Gegeben** mehrere Personen treten im selben Browser in verschiedenen Fenstern bei, **dann** bleibt jedes Fenster eine eigene Person.

## US-3: Frage freigeben

**Als** Spielleitung **möchte ich** die nächste Frage freigeben, **damit** alle gleichzeitig antworten.

- **Gegeben** mindestens eine Person ist beigetreten, **wenn** die Spielleitung die erste bzw. nächste Frage freigibt, **dann** zeigen alle Fenster innerhalb von 2 Sekunden dieselbe Frage mit den Antwortoptionen.
- **Gegeben** eine freigegebene, noch nicht aufgelöste Frage, **dann** enthält keine Antwort des Servers an Spieler\*innen die richtige Antwort.
- **Gegeben** eine noch nicht aufgelöste Frage, **wenn** die Spielleitung die nächste Frage freigeben will, **dann** wird die Aktion abgelehnt.

## US-4: Frage beantworten

**Als** Spieler\*in **möchte ich** eine freigegebene Frage beantworten, **damit** ich Punkte sammeln kann.

- **Gegeben** eine freigegebene Frage, **wenn** ich eine Antwort abgebe, **dann** ist sie gespeichert und kann nicht mehr geändert werden.
- Jede Person kann nur für sich selbst antworten.
- **Gegeben** eine freigegebene Frage, **wenn** ich eine Antwort zu einer anderen Frage oder eine nicht vorhandene Antwortoption abgebe, **dann** wird sie nicht angenommen.
- **Gegeben** eine freigegebene Frage, **dann** sieht die Spielleitung, wie viele Antworten bereits eingegangen sind.

## US-5: Frage auflösen und Rangliste

**Als** Spielleitung **möchte ich** die aktuelle Frage auflösen, **damit** alle sehen, wer richtig lag und wo sie in der Rangliste stehen.

- **Gegeben** eine freigegebene Frage, **wenn** die Spielleitung sie auflöst, **dann** sehen alle die richtige Antwort, und alle Spieler\*innen sehen, ob ihre Antwort richtig war.
- **Gegeben** noch nicht alle haben geantwortet, **wenn** die Spielleitung auflöst, **dann** wird die Frage aufgelöst; fehlende Antworten zählen 0 Punkte.
- **Gegeben** eine aufgelöste Frage, **wenn** noch jemand antworten will, **dann** wird die Antwort nicht angenommen.
- **Gegeben** eine aufgelöste Frage, **dann** zeigen alle Fenster dieselbe Rangliste.
- Für jede richtige Antwort gibt es 1 Punkt, für eine falsche oder fehlende 0 Punkte.
- Die Rangliste ist absteigend nach Punkten sortiert. Bei Gleichstand teilen sich die Personen den Platz, der nächste Platz wird übersprungen (z. B. 1, 1, 3). Personen mit gleichem Platz stehen alphabetisch nach Namen sortiert.
- **Gegeben** zwei laufende Runden, **dann** sind Antworten und Ranglisten voneinander getrennt.

## US-6: Runde beenden

**Als** Spielleitung **möchte ich** die Runde nach der letzten Frage beenden, **damit** alle das Endergebnis sehen.

- **Gegeben** die letzte Frage ist aufgelöst, **wenn** die Spielleitung die Runde beendet, **dann** zeigen alle Fenster die Endrangliste.
- **Gegeben** eine beendete Runde, **dann** sind keine Antworten und kein Beitritt mehr möglich.
- **Gegeben** eine beendete Runde, **wenn** die Spielleitung eine neue Runde eröffnet, **dann** erhält diese einen neuen Beitrittscode, und Teilnehmende und Punkte werden nicht übernommen.
