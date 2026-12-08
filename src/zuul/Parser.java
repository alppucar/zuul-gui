// Übung 01.12.: Alle Klassen liegen jetzt im Paket (package) zuul, so wie NetBeans es für Projekte anlegt.
package zuul;

// Import: Die Klasse Scanner aus java.util liest Text. Übung 01.12.: Sie zerlegt jetzt nur noch den übergebenen String in Wörter.
import java.util.Scanner;

/**
 * Dieser Parser wandelt Benutzereingaben in
 * Befehle für das Adventure-Game um. Bei jedem Aufruf bekommt er eine
 * Zeile (String aus der GUI) und interpretiert sie als Befehl aus bis zu
 * zwei Wörtern. Er liefert den Befehl als Objekt der Klasse Befehl zurück.
 *
 * @author  Michael Kölling und David J. Barnes
 * @version 2008.03.30
 */
// Klassendeklaration: Der Parser übersetzt Texteingaben in Befehl-Objekte.
class Parser
{
    // Attribut befehle vom Typ Befehlswoerter: kennt alle gültigen Befehlswörter.
    private Befehlswoerter befehle;
    // Übung 01.12.: ENTFERNT: Das Attribut "private Scanner leser" (las von System.in, der Konsole).
    // Der Text kommt jetzt als Parameter von der GUI (Textfeld), deshalb braucht der Parser keinen Leser mehr.

    /**
     * Erzeuge einen Parser. Übung 01.12.: Er liest nicht mehr von der Konsole, sondern bekommt
     * die Eingabe als String übergeben (siehe liefereBefehl(String)).
     */
    // Konstruktor ohne Parameter.
    public Parser()
    {
        // Ein Befehlswoerter-Objekt wird erzeugt und im Attribut befehle gespeichert.
        befehle = new Befehlswoerter();
        // Übung 01.12.: ENTFERNT: leser = new Scanner(System.in); (keine Konsoleneingabe mehr).
    }

    /**
     * Übung 01.12.: Wandle die übergebene Eingabezeile in einen Befehl um.
     * @param eingabezeile Der Text, den der Spieler im Textfeld der GUI eingegeben hat.
     * @return Der Befehl des Benutzers als Befehl-Objekt.
     */
    // Methode liefereBefehl: Rückgabewert ist ein neues Befehl-Objekt (entspricht getCommand auf dem Übungsblatt).
    // Übung 01.12.: NEU ist der Parameter eingabezeile (String). ALT: public Befehl liefereBefehl() ohne Parameter.
    public Befehl liefereBefehl(String eingabezeile)
    {
        // Übung 01.12.: ENTFERNT: die lokale Variable eingabezeile (sie ist jetzt der Parameter).
        // Lokale Variablen für das erste und zweite Wort; Startwert null (= noch kein Wort).
        String wort1 = null;
        String wort2 = null;

        // Übung 01.12.: ENTFERNT: System.out.print("> ") und leser.nextLine().
        // Die Zeile liegt schon im Parameter eingabezeile; die GUI hat sie aus dem Textfeld geholt.

        // Ein Scanner zerlegt die Zeile in einzelne Wörter (getrennt durch Leerzeichen).
        Scanner zerleger = new Scanner(eingabezeile);
        // hasNext() prüft, ob noch ein Wort vorhanden ist.
        if(zerleger.hasNext()) {
            // next() liefert das nächste Wort: das erste Wort.
            wort1 = zerleger.next();
            // Gibt es noch ein Wort?
            if (zerleger.hasNext()) {
                // Das zweite Wort lesen; der Rest der Zeile wird ignoriert.
                wort2 = zerleger.next();
            }
        }

        // Prüfen, ob das erste Wort ein gültiger Befehl ist (Methodenaufruf an befehle).
        if(befehle.istBefehl(wort1)) {
            // Gültig: neues Befehl-Objekt mit beiden Wörtern erzeugen und zurückgeben.
            return new Befehl(wort1, wort2);
        }
        else {
            // Ungültig: Befehl-Objekt mit null als Befehlswort = "unbekannter Befehl".
            return new Befehl(null, wort2);
        }
    }

    /**
     * Blatt 3, Aufgabe 6 / Blatt 4, Aufgabe 3: Liefere eine Liste aller gültigen Befehlswörter als String.
     * @return Die Befehlswörter als Zeichenkette.
     */
    // Methode zeigeBefehle(): wird von Spiel aufgerufen und leitet den Auftrag weiter.
    // Der Parser besitzt das Attribut befehle (Typ Befehlswoerter) - bestehender Zugriffsweg,
    // es entsteht also KEINE neue Kopplung zwischen Spiel und Befehlswoerter.
    // Übung 01.12.: Rückgabewert String statt void (ALT: public void zeigeBefehle()).
    public String zeigeBefehle()
    {
        // Delegation: Aufruf der Methode gibAlleBefehleAlsString() am Objekt befehle;
        // Übung 01.12.: Das Ergebnis wird mit return an Spiel weitergereicht.
        return befehle.gibAlleBefehleAlsString();
    }
}
