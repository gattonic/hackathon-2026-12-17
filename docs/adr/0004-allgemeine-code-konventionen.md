# ADR-0004: Allgemeine Code-Konventionen

- **Status:** akzeptiert

## Kontext
Unabhängig von der gewählten Architektur sollen Abhängigkeiten explizit, Klassen testbar und Logs einheitlich sein.

## Entscheidung
- Abhängigkeiten per Konstruktor-Injektion, kein `@Autowired` auf Feldern.
- Logging über SLF4J; kein `System.out`/`System.err`, kein `java.util.logging`.
- Keine zyklischen Abhängigkeiten zwischen Paketen unter `de.adesso.hackathon.quiz`.

## Konsequenzen
- Klassen lassen sich ohne Spring-Kontext mit eigenen Abhängigkeiten testen.
