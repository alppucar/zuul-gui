// Übung 01.12.: Alle Klassen liegen jetzt im Paket (package) zuul, so wie NetBeans es für Projekte anlegt.
package zuul;

// Import: Wir holen die Klasse HashMap aus der Java-Bibliothek java.util.
// Eine HashMap ist ein assoziativer Speicher: Sie verbindet einen Schlüssel mit einem Wert.
import java.util.HashMap;
// Import: Die Schnittstelle (Interface) Set steht für eine Menge ohne doppelte Elemente.
// Wir brauchen sie für keySet(), das alle Schlüssel der HashMap als Menge liefert.
import java.util.Set;

/**
 * Diese Klasse modelliert Räume in der Welt von Zuul.
 *
 * Ein "Raum" repräsentiert einen Ort in der virtuellen Landschaft des
 * Spiels. Ein Raum ist mit anderen Räumen über Ausgänge verbunden.
 * Die Ausgänge werden in einer HashMap gespeichert: Schlüssel ist der
 * Name der Richtung (z.B. "north", "up"), Wert ist der benachbarte Raum.
 *
 * Blatt 4, Aufgabe 4: Ein Raum kann außerdem beliebig viele Gegenstände enthalten
 * (HashMap gegenstaende: Schlüssel = Name, Wert = Gegenstand-Objekt).
 *
 * @author  Michael Kölling und David J. Barnes (überarbeitet: Aufgabenblätter Klassenentwurf 2, 3 und 4)
 * @version 2026.11.17
 */
// Klassendeklaration: Hier beginnt die Klasse Raum. Aus ihr werden später Objekte (Räume) erzeugt.
class Raum
{
    // Attribut (Instanzvariable) beschreibung vom Typ String.
    // private = Kapselung (Aufgabe 2.1): Nur die Klasse Raum selbst darf direkt darauf zugreifen.
    private String beschreibung;

    // Attribut ausgaenge vom Typ HashMap<String, Raum> (Aufgabe 3.1).
    // Schlüssel (String) = Richtung, z.B. "east"; Wert (Raum) = der Nachbarraum in dieser Richtung.
    // Statt vier einzelner Attribute (nord, ost, süd, west) gibt es nur noch eine Sammlung.
    private HashMap<String, Raum> ausgaenge;

    // Blatt 4, Aufgabe 4: Neues Attribut (Instanzvariable) gegenstaende vom Typ HashMap<String, Gegenstand>.
    // Schlüssel (String) = Name des Gegenstands, z.B. "buch"; Wert (Gegenstand) = das Gegenstand-Objekt.
    // Eine Sammlung statt eines einzelnen Attributs: So kann ein Raum 0, 1 oder viele Gegenstände haben.
    // HashMap wie bei ausgaenge: Man findet einen Gegenstand direkt über seinen Namen (später z.B. "take buch").
    // Das ist die Assoziation Raum 1 --- 0..* Gegenstand; der Gegenstand selbst kennt seinen Raum nicht (lose Kopplung).
    private HashMap<String, Gegenstand> gegenstaende;

    /**
     * Erzeuge einen Raum mit einer Beschreibung. Ein Raum
     * hat anfangs keine Ausgänge.
     * @param beschreibung enthält eine Beschreibung in der Form
     *        "in einer Küche" oder "auf einem Sportplatz".
     */
    // Konstruktor: wird bei "new Raum(...)" aufgerufen und initialisiert das neue Objekt.
    // Parameter beschreibung: der Text, der den Raum beschreibt.
    public Raum(String beschreibung)
    {
        // this.beschreibung = das Attribut des Objekts; beschreibung (rechts) = der Parameter.
        // "this" ist nötig, weil Parameter und Attribut gleich heißen.
        this.beschreibung = beschreibung;
        // Ein neues, leeres HashMap-Objekt wird erzeugt (Instanziierung) und im Attribut gespeichert.
        // Am Anfang hat der Raum also noch keine Ausgänge.
        ausgaenge = new HashMap<String, Raum>();
        // Blatt 4, Aufgabe 4: Auch für die Gegenstände wird eine neue, leere HashMap erzeugt (Instanziierung).
        // Ohne diese Zeile wäre das Attribut null und put()/get() würden einen Fehler (NullPointerException) auslösen.
        gegenstaende = new HashMap<String, Gegenstand>();
    }

    /**
     * Blatt 4, Aufgabe 4: Lege einen Gegenstand in diesen Raum.
     * @param name       Der Name des Gegenstands (Schlüssel), z.B. "buch".
     * @param gegenstand Das Gegenstand-Objekt, das abgelegt wird.
     */
    // Neue Methode gegenstandAblegen: verändernde Methode, Rückgabetyp void.
    // Parameter name (String) = Schlüssel, Parameter gegenstand (Gegenstand) = Wert.
    public void gegenstandAblegen(String name, Gegenstand gegenstand)
    {
        // put(schluessel, wert) speichert das Schlüssel-Wert-Paar in der HashMap gegenstaende.
        gegenstaende.put(name, gegenstand);
    }

    /**
     * Blatt 4, Aufgabe 4: Liefere den Gegenstand mit dem angegebenen Namen.
     * @param name Der Name des gesuchten Gegenstands.
     * @return Der Gegenstand oder null, wenn er nicht in diesem Raum liegt.
     */
    // Neue Methode gibGegenstand: sondierende Methode (Getter) mit Parameter name.
    // Rückgabewert vom Typ Gegenstand (oder null, wenn es keinen mit diesem Namen gibt).
    public Gegenstand gibGegenstand(String name)
    {
        // get(schluessel) liefert den passenden Wert aus der HashMap oder null.
        return gegenstaende.get(name);
    }

    /**
     * Blatt 5, Aufgabe 3: Entferne einen Gegenstand aus diesem Raum (z.B. weil der Spieler ihn aufgenommen hat).
     * @param name Der Name des Gegenstands (Schlüssel).
     * @return Der entfernte Gegenstand oder null, wenn er nicht in diesem Raum lag.
     */
    // Blatt 5: Neue verändernde Methode entferneGegenstand mit Parameter name und Rückgabewert Gegenstand.
    // Sie ist das Gegenstück zu gegenstandAblegen(): put(...) legt hinein, remove(...) nimmt heraus.
    public Gegenstand entferneGegenstand(String name)
    {
        // remove(schluessel) löscht den Eintrag aus der HashMap und liefert den gelöschten Wert (oder null).
        return gegenstaende.remove(name);
    }

    /**
     * Aufgabe 3.2: Definiere einen Ausgang dieses Raums.
     * @param richtung Die Richtung des Ausgangs (z.B. "north", "up").
     * @param raum     Der Raum, der in dieser Richtung liegt.
     */
    // Methode setzeAusgang: verändernde Methode (Setter), Rückgabetyp void = gibt nichts zurück.
    // Parameter richtung (String) und raum (Raum): welcher Nachbarraum in welcher Richtung liegt.
    // Vorteil: Für jede neue Richtung (z.B. "up", "down") muss die Methode NICHT geändert werden.
    public void setzeAusgang(String richtung, Raum raum)
    {
        // put(schluessel, wert) speichert ein Schlüssel-Wert-Paar in der HashMap.
        // Gibt es den Schlüssel schon, wird der alte Wert überschrieben.
        ausgaenge.put(richtung, raum);
    }

    /**
     * Aufgabe 2.1 / 3.2: Liefere den Raum, der in der angegebenen Richtung liegt.
     * @param richtung Die gewünschte Richtung.
     * @return Der benachbarte Raum oder null, wenn es dort keinen Ausgang gibt.
     */
    // Methode gibAusgang: sondierende Methode (Getter) mit Parameter richtung.
    // Rückgabewert vom Typ Raum: der Nachbarraum in dieser Richtung.
    // Die Klasse Spiel fragt so den Raum, statt auf seine Attribute direkt zuzugreifen (lose Kopplung).
    public Raum gibAusgang(String richtung)
    {
        // get(schluessel) liefert den zum Schlüssel gehörenden Wert,
        // oder null, wenn der Schlüssel nicht existiert (= dort ist keine Tür).
        return ausgaenge.get(richtung);
    }

    /**
     * Aufgabe 2.3 / 3.3: Liefere alle Ausgänge dieses Raums als String,
     * z.B. "Ausgänge: north west".
     * @return Die Ausgänge als Zeichenkette.
     */
    // Methode gibAusgaengeAlsString: Rückgabewert vom Typ String.
    // Der Raum ist selbst dafür zuständig, seine Ausgänge zu beschreiben (hohe Kohäsion).
    public String gibAusgaengeAlsString()
    {
        // Lokale Variable ausgabe: Startwert des Ergebnis-Strings.
        String ausgabe = "Ausg\u00e4nge:";
        // keySet() liefert alle Schlüssel der HashMap (also alle Richtungen) als Menge (Set).
        Set<String> schluessel = ausgaenge.keySet();
        // For-Each-Schleife: durchläuft jedes Element der Menge; ausgang ist jeweils eine Richtung.
        for (String ausgang : schluessel) {
            // String-Verkettung mit +: Leerzeichen und Richtung werden an ausgabe angehängt.
            ausgabe = ausgabe + " " + ausgang;
        }
        // return gibt den fertigen String an den Aufrufer zurück.
        return ausgabe;
    }

    /**
     * Aufgabenblatt 3, Aufgabe 3: Liefere die komplette Beschreibung des Raums
     * inklusive Ausgänge, z.B.
     *     Sie sind in der Cafeteria der Uni
     *     Ausgänge: east
     * @return Die lange Beschreibung als String.
     */
    // Methode gibLangeBeschreibung: Rückgabewert vom Typ String.
    // Der Raum legt jetzt SELBST fest, woraus seine Information besteht (Beschreibung + Ausgänge).
    // Die Klasse Spiel muss das nicht mehr wissen -> weniger Kopplung an die Klasse Raum.
    public String gibLangeBeschreibung()
    {
        // ALT (Blatt 3): return "Sie sind " + beschreibung + "\n" + gibAusgaengeAlsString();
        // NEU (Blatt 4, Aufgabe 4): Zusätzlich eine dritte Zeile mit den Gegenständen im Raum.
        // Verkettung: Text + Attribut beschreibung + Zeilenumbruch (\n) + Ausgänge + \n + Gegenstände.
        // Die Klasse Spiel muss dafür NICHT geändert werden, weil sie nur gibLangeBeschreibung() aufruft.
        return "Sie sind " + beschreibung + "\n" + gibAusgaengeAlsString()
               + "\n" + gibGegenstaendeAlsString();
    }

    /**
     * Blatt 4, Aufgabe 4: Liefere alle Gegenstände dieses Raums als String,
     * z.B. "Gegenstände: akte (Gewicht: 1) pflanze (Gewicht: 5)"
     * oder "Keine Gegenstände.", wenn der Raum leer ist.
     * @return Die Gegenstände als Zeichenkette.
     */
    // Neue private Hilfsmethode: nur innerhalb der Klasse Raum aufrufbar (Kapselung).
    // Rückgabewert vom Typ String; aufgebaut wie gibAusgaengeAlsString().
    private String gibGegenstaendeAlsString()
    {
        // isEmpty() liefert true, wenn die HashMap keine Einträge hat.
        if (gegenstaende.isEmpty()) {
            // Raum ohne Gegenstände: feste Meldung zurückgeben und Methode beenden.
            return "Keine Gegenst\u00e4nde.";
        }
        // Lokale Variable ausgabe: Startwert des Ergebnis-Strings.
        String ausgabe = "Gegenst\u00e4nde:";
        // keySet() liefert alle Schlüssel (Namen der Gegenstände) als Menge (Set).
        Set<String> namen = gegenstaende.keySet();
        // For-Each-Schleife: name ist nacheinander jeder Name aus der Menge.
        for (String name : namen) {
            // get(name) holt das Gegenstand-Objekt; gibGewicht() ist ein Methodenaufruf an diesem Objekt.
            // Der Raum fragt den Gegenstand nach seinem Gewicht, statt auf dessen Attribut zuzugreifen (Kapselung).
            ausgabe = ausgabe + " " + name + " (Gewicht: " + gegenstaende.get(name).gibGewicht() + ")";
        }
        // Den fertigen String an den Aufrufer (gibLangeBeschreibung) zurückgeben.
        return ausgabe;
    }

    /**
     * @return Die Beschreibung dieses Raums.
     */
    // Methode gibBeschreibung: Getter, Rückgabewert = Wert des Attributs beschreibung.
    public String gibBeschreibung()
    {
        // Gibt den Inhalt des privaten Attributs nach außen zurück (lesender Zugriff).
        return beschreibung;
    }
}
