// Übung 01.12.: Alle Klassen liegen jetzt im Paket (package) zuul, so wie NetBeans es für Projekte anlegt.
package zuul;

/**
 * Diese Klasse hält eine Aufzählung aller Befehlswörter, die dem
 * Spiel bekannt sind. Mit ihrer Hilfe werden eingetippte Befehle erkannt.
 *
 * @author  Michael Kölling und David J. Barnes
 * @version 2008.03.30
 */
// Klassendeklaration: Befehlswoerter verwaltet die Liste der gültigen Befehle.
class Befehlswoerter
{
    // Attribut: ein Array (Feld) von Strings mit den gültigen Befehlswörtern.
    // static = gehört zur Klasse, nicht zu einem einzelnen Objekt (Klassenvariable).
    // final = Konstante, darf nach der Initialisierung nicht mehr geändert werden.
    // Blatt 3, Aufgabe 5.1: Der Befehl "look" steht im Array (wird jetzt auch in Spiel verarbeitet).
    // Blatt 4, Aufgabe 2.1: Das ist genau diese Aufgabe - "look" ist hier schon eingetragen (Array-Element).
    private static final String gueltigeBefehle[] = {
        "go", "quit", "help", "look", "take", "inventory"
    };
    // Blatt 5: Neue Befehlswörter "take" (Gegenstand aufnehmen) und "inventory" (Rucksack anzeigen).
    // Weil gibAlleBefehleAlsString() das Array durchläuft, erscheinen sie automatisch in der Hilfe (help).

    /**
     * Konstruktor - initialisiere die Befehlswörter.
     */
    // Konstruktor ohne Parameter; es ist nichts zu tun, weil das Array schon initialisiert ist.
    public Befehlswoerter()
    {
        // nichts zu tun momentan...
    }

    /**
     * Prüfe, ob eine gegebene Zeichenkette ein gültiger Befehl ist.
     * @return true, wenn die Zeichenkette ein gültiger Befehl ist, sonst false.
     */
    // Methode mit Parameter eingabe (String) und Rückgabewert boolean.
    public boolean istBefehl(String eingabe)
    {
        // for-Schleife: Zählvariable i läuft von 0 bis zur Länge des Arrays minus 1.
        for(int i = 0; i < gueltigeBefehle.length; i++) {
            // Vergleicht das i-te Befehlswort mit der Eingabe (equals = Inhaltsvergleich).
            if(gueltigeBefehle[i].equals(eingabe))
                // Treffer gefunden: true zurückgeben und Methode beenden.
                return true;
        }
        // Schleife ohne Treffer durchlaufen: Die Eingabe ist kein gültiger Befehl.
        return false;
    }

    /**
     * Blatt 3, Aufgabe 6 / Blatt 4, Aufgabe 3: Liefere alle gültigen Befehlswörter als String.
     * Übung 01.12.: Die Methode gibt nichts mehr auf der Konsole aus, sondern liefert den Text zurück.
     * @return Die Befehlswörter als Zeichenkette, z.B. "   go quit help look".
     */
    // Übung 01.12.: ALT: public void alleAusgeben() mit System.out.print(...).
    // NEU: Rückgabewert vom Typ String statt void. Der Name heißt jetzt gibAlleBefehleAlsString(),
    // passend zu gibAusgaengeAlsString() in der Klasse Raum. Kein System.out mehr: nur die GUI darf ausgeben.
    // Kommt ein neuer Befehl ins Array, erscheint er automatisch in der Hilfe.
    public String gibAlleBefehleAlsString()
    {
        // Übung 01.12.: Lokale Variable ausgabe sammelt den Text (Startwert: die Einrückung "  ").
        String ausgabe = "  ";
        // For-Each-Schleife: befehl nimmt nacheinander jedes Element des Arrays gueltigeBefehle an.
        for (String befehl : gueltigeBefehle) {
            // Übung 01.12.: Befehlswort und ein Leerzeichen werden per String-Verkettung (+) angehängt.
            ausgabe = ausgabe + " " + befehl;
        }
        // Übung 01.12.: Der fertige String wird an den Aufrufer zurückgegeben (Rückgabewert).
        return ausgabe;
    }
}
