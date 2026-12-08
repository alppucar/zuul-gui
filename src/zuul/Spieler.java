// Blatt 5: Neue Klasse Spieler (Aufgabe 2) im Paket zuul.
package zuul;

// Blatt 5: Import der Klasse ArrayList aus java.util. Eine ArrayList ist eine Liste mit veränderlicher Länge
// (anders als ein Array); sie behält die Reihenfolge, in der Elemente hinzugefügt werden.
import java.util.ArrayList;

/**
 * Blatt 5, Aufgabe 2: Ein Spieler hat einen Namen, einen Rucksack mit Gegenständen
 * und eine bestimmte Kraft. Die Kraft legt fest, wie viel Gewicht er insgesamt tragen kann.
 *
 * @author  Alp Uçar (Aufgabenblatt Klassenentwurf 5)
 * @version 08.12.2026
 */
// Klassendeklaration: Aus der Klasse Spieler werden Spieler-Objekte erzeugt.
// Eigene Klasse (hohe Kohäsion): Alles, was den Spieler betrifft, steht an EINER Stelle (nicht in Spiel).
class Spieler
{
    // Attribut (Instanzvariable) name vom Typ String: der Name des Spielers.
    // private = Kapselung: Zugriff nur über Methoden der Klasse.
    private String name;
    // Attribut rucksack vom Typ ArrayList<Gegenstand>: die Gegenstände, die der Spieler trägt.
    // Das Diagramm zeigt nur "ArrayList"; durch <Gegenstand> (Generics) legen wir fest, was in die Liste darf.
    // Aggregation: Spieler 1 --- 0..* Gegenstand (der Spieler kann 0, 1 oder viele Gegenstände tragen).
    private ArrayList<Gegenstand> rucksack;
    // Attribut kraft vom Typ double (Kommazahl): das maximale Gesamtgewicht, das der Spieler tragen kann.
    private double kraft;

    /**
     * Erzeuge einen Spieler mit einem Namen und einem leeren Rucksack.
     * @param name Der Name des Spielers.
     */
    // Konstruktor: heißt wie die Klasse, hat keinen Rückgabetyp und wird bei "new Spieler(...)" aufgerufen.
    // Parameter name (String): der Name, den der Spieler bekommen soll.
    public Spieler(String name)
    {
        // this.name = Attribut; name (rechts) = Parameter. "this" ist nötig, weil beide gleich heißen.
        this.name = name;
        // Ein neues, leeres ArrayList-Objekt wird erzeugt (Instanziierung). Ohne diese Zeile wäre rucksack null
        // und add() würde eine NullPointerException auslösen.
        rucksack = new ArrayList<Gegenstand>();
        // Startwert für die Kraft: 10.0 = der Spieler kann insgesamt Gegenstände bis Gewicht 10 tragen.
        // Begründung: Die Gewichte der Gegenstände im Spiel liegen zwischen 1 und 5; bei Kraft 10 passen
        // einige Dinge in den Rucksack, aber nicht alle (zusammen wiegen sie 12). Das macht das Spiel interessant.
        kraft = 10.0;
    }

    /**
     * Füge einen Gegenstand dem Rucksack hinzu, wenn der Spieler ihn noch tragen kann.
     * @param gegenstand Der Gegenstand, der aufgenommen werden soll.
     * @return true, wenn der Gegenstand im Rucksack ist; false, wenn er zu schwer ist.
     */
    // Öffentliche Methode (+ im UML) mit Parameter gegenstand (Typ Gegenstand) und Rückgabewert boolean.
    public boolean fuegeHinzu(Gegenstand gegenstand)
    {
        // Die private Hilfsmethode pruefeObKraft prüft, ob das Gewicht des Gegenstands noch passt.
        // gibGewicht() ist ein Methodenaufruf am Objekt gegenstand (Getter, Kapselung).
        if (pruefeObKraft(gegenstand.gibGewicht())) {
            // add(element) hängt den Gegenstand ans Ende der ArrayList an.
            rucksack.add(gegenstand);
            // true = Erfolg: Der Gegenstand wurde aufgenommen.
            return true;
        }
        // Sonst (zu schwer): nichts verändern und false zurückgeben (Misserfolg).
        return false;
    }

    /**
     * Prüfe, ob der Spieler zusätzlich zu seinem Rucksack noch ein bestimmtes Gewicht tragen kann.
     * @param gewicht Das Gewicht des neuen Gegenstands.
     * @return true, wenn Gesamtgewicht + gewicht höchstens der Kraft entspricht.
     */
    // Private Methode (- im UML): nur innerhalb von Spieler aufrufbar (Kapselung), ein Hilfsmittel für fuegeHinzu.
    // Parameter gewicht (int), Rückgabewert boolean.
    private boolean pruefeObKraft(int gewicht)
    {
        // Der Vergleich <= ergibt direkt true oder false. gibGesamtgewicht() liefert das Gewicht des Rucksacks.
        // int + int wird mit double verglichen (automatische Typumwandlung int -> double).
        return gibGesamtgewicht() + gewicht <= kraft;
    }

    /**
     * Liefere den Inhalt des Rucksacks als Text.
     * @return Die Gegenstände im Rucksack als String (oder eine Meldung, dass er leer ist).
     */
    // Öffentliche Methode (+ im UML) ohne Parameter, Rückgabewert String. Der Name stammt aus dem Diagramm
    // (englisch "get ... AsString"); sie ähnelt gibAusgaengeAlsString() in der Klasse Raum.
    public String getInventarAsString()
    {
        // isEmpty() liefert true, wenn die ArrayList keine Elemente enthält.
        if (rucksack.isEmpty()) {
            // Leerer Rucksack: feste Meldung zurückgeben und Methode beenden.
            return "Ihr Rucksack ist leer.";
        }
        // Lokale Variable ausgabe: der Anfang des Ergebnis-Strings (mit Gewichtsanzeige).
        String ausgabe = "Rucksack von " + name + " (Gewicht " + gibGesamtgewicht() + " von " + kraft + "):";
        // For-Each-Schleife: gegenstand nimmt nacheinander jedes Element der ArrayList an.
        for (Gegenstand gegenstand : rucksack) {
            // String-Verkettung: Zeilenumbruch, Bindestrich und die lange Beschreibung des Gegenstands.
            ausgabe = ausgabe + "\n - " + gegenstand.gibLangeBeschreibung();
        }
        // Den fertigen String an den Aufrufer zurückgeben.
        return ausgabe;
    }

    // ---------------------------------------------------------------------------------------------
    // Blatt 5, Zusatz: weitere sinnvolle Methoden (stehen nicht im UML-Diagramm der Aufgabe).
    // ---------------------------------------------------------------------------------------------

    /**
     * Blatt 5, Zusatz: Liefere den Namen des Spielers.
     * @return Der Name.
     */
    // Zusatz: Getter (sondierende Methode) für das private Attribut name.
    public String gibName()
    {
        return name;
    }

    /**
     * Blatt 5, Zusatz: Liefere die Kraft (das maximal tragbare Gesamtgewicht).
     * @return Die Kraft als double.
     */
    // Zusatz: Getter für das private Attribut kraft.
    public double gibKraft()
    {
        return kraft;
    }

    /**
     * Blatt 5, Zusatz: Liefere das Gesamtgewicht aller Gegenstände im Rucksack.
     * @return Die Summe der Gewichte.
     */
    // Zusatz: Wird von pruefeObKraft() und getInventarAsString() gebraucht (keine Code-Duplizierung).
    public int gibGesamtgewicht()
    {
        // Lokale Variable summe (int), Startwert 0.
        int summe = 0;
        // For-Each-Schleife über alle Gegenstände im Rucksack.
        for (Gegenstand gegenstand : rucksack) {
            // += addiert das Gewicht des aktuellen Gegenstands zur Summe.
            summe += gegenstand.gibGewicht();
        }
        // Rückgabewert: die fertige Summe.
        return summe;
    }

    /**
     * Blatt 5, Zusatz: Entferne einen Gegenstand aus dem Rucksack (z.B. für einen späteren Befehl "drop").
     * @param gegenstand Der Gegenstand, der abgelegt werden soll.
     * @return true, wenn der Gegenstand im Rucksack war und entfernt wurde, sonst false.
     */
    // Zusatz: remove(objekt) der ArrayList liefert true, wenn das Objekt in der Liste war.
    public boolean entferne(Gegenstand gegenstand)
    {
        return rucksack.remove(gegenstand);
    }
}
