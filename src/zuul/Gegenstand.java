// Übung 01.12.: Alle Klassen liegen jetzt im Paket (package) zuul, so wie NetBeans es für Projekte anlegt.
package zuul;

/**
 * Blatt 4, Aufgabe 4: Diese Klasse modelliert Gegenstände in der Welt von Zuul.
 *
 * Ein Gegenstand hat eine Beschreibung und ein Gewicht. Gegenstände
 * liegen in Räumen. Ein Gegenstand weiß aber NICHT, in welchem Raum er liegt;
 * nur der Raum kennt seine Gegenstände (lose Kopplung).
 *
 * @author  Alp Uçar (Aufgabenblatt Klassenentwurf 4)
 * @version 17.11.2026
 */
// Klassendeklaration: Aus der Klasse Gegenstand werden später Gegenstand-Objekte erzeugt.
// Eigene Klasse statt nur eines Strings im Raum: Alles über Gegenstände steht an EINER Stelle (hohe Kohäsion).
class Gegenstand
{
    // Attribut (Instanzvariable) beschreibung vom Typ String, z.B. "ein dickes Informatik-Buch".
    // private = Kapselung: Von außen kommt man nur über Methoden an den Wert.
    private String beschreibung;
    // Attribut gewicht vom Typ int (ganze Zahl), z.B. 2.
    private int gewicht;

    /**
     * Erzeuge einen Gegenstand mit Beschreibung und Gewicht.
     * @param beschreibung Die Beschreibung des Gegenstands.
     * @param gewicht      Das Gewicht des Gegenstands.
     */
    // Konstruktor: wird bei "new Gegenstand(...)" aufgerufen und initialisiert das neue Objekt.
    // Zwei Parameter: beschreibung (String) und gewicht (int).
    public Gegenstand(String beschreibung, int gewicht)
    {
        // this.beschreibung = Attribut des Objekts; beschreibung (rechts) = Parameter.
        this.beschreibung = beschreibung;
        // Das Gewicht aus dem Parameter wird im Attribut gewicht gespeichert.
        this.gewicht = gewicht;
    }

    /**
     * @return Die Beschreibung dieses Gegenstands.
     */
    // Methode gibBeschreibung: Getter (sondierende Methode), Rückgabewert vom Typ String.
    public String gibBeschreibung()
    {
        // Wert des privaten Attributs beschreibung zurückgeben (nur lesender Zugriff).
        return beschreibung;
    }

    /**
     * @return Das Gewicht dieses Gegenstands.
     */
    // Methode gibGewicht: Getter, Rückgabewert vom Typ int.
    public int gibGewicht()
    {
        // Wert des privaten Attributs gewicht zurückgeben.
        return gewicht;
    }

    /**
     * Liefere eine lange Beschreibung, z.B. "ein dickes Informatik-Buch (Gewicht: 2)".
     * @return Beschreibung und Gewicht als String.
     */
    // Methode gibLangeBeschreibung: Rückgabewert vom Typ String.
    // Der Gegenstand beschreibt sich selbst (Zuständigkeit liegt bei der Klasse Gegenstand).
    public String gibLangeBeschreibung()
    {
        // String-Verkettung mit +: Beschreibung, Text und die Zahl gewicht werden zusammengefügt.
        return beschreibung + " (Gewicht: " + gewicht + ")";
    }
}
