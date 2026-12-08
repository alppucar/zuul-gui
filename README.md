# Zuul-GUI (NetBeans-Projekt)

Die Welt von Zuul mit Swing-Oberfläche (Übung 01.12.2026, Aufgabe 1).
Gebaut für **Apache NetBeans IDE 32** und **OpenJDK 21**.

## So öffnest du das Projekt am Uni-Rechner

1. Auf GitHub: **Code → Download ZIP** (oder die ZIP-Datei aus dem Chat benutzen).
2. ZIP **entpacken** (z. B. auf den Desktop oder ein USB-Laufwerk).
3. In NetBeans: **Datei → Projekt öffnen…**, den entpackten Ordner `Zuul-GUI` auswählen (er hat ein kleines Kaffeetassen-Symbol) → **Projekt öffnen**.
4. Mit **Run** (grüner Pfeil, oder F6) starten. Hauptklasse ist `zuul.GUI`.
5. Im Fenster: **Spiel starten** klicken, dann Befehle (`help`, `look`, `go east`, `quit`) ins Textfeld tippen und ENTER drücken.

Das Fenster kannst du im NetBeans-Designer bearbeiten: `src/zuul/GUI.java` öffnen → Reiter **Design**.

## Klassen

| Klasse | Aufgabe |
|---|---|
| `GUI` | Fenster mit TextArea (Ausgabe), TextField (Eingabe), Buttons „Spiel starten“ und „Beenden“ |
| `Spiel` | Spiellogik: `spielen()` liefert den Begrüßungstext, `ausfuehren(String)` liefert die Antwort |
| `Parser`, `Befehl`, `Befehlswoerter` | Eingabe in Befehle umwandeln |
| `Raum`, `Gegenstand` | Räume mit Ausgängen und Gegenständen |
| `Spieler` | Blatt 5: Name, Rucksack (ArrayList) und Kraft; `fuegeHinzu`, `getInventarAsString` |

## Befehle im Spiel

`go <richtung>`, `look`, `help`, `quit`, **`take <name>`** (Gegenstand aufnehmen, z. B. `take laptop`), **`inventory`** (Rucksack anzeigen). Die Kraft des Spielers ist 10.0: Ist der Gegenstand zu schwer, bleibt er im Raum.

## Dokumentation (Aufgabenblatt Klassenentwurf 5)

Im Ordner `Dokumentation/`: `Blatt5_Loesungen.docx` / `.pdf` (Antworten zu Aufgabe 1–3, Anwendungsfallbeschreibung), `Klassendiagramm_Spieler_Blatt5.png`, `Anwendungsfalldiagramm_Gegenstand_aufnehmen.png`.

Änderungen der Übung vom 01.12. sind im Quelltext mit `// Übung 01.12.:` markiert, die von Blatt 5 mit `// Blatt 5:`.
