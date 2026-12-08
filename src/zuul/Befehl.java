// Übung 01.12.: Alle Klassen liegen jetzt im Paket (package) zuul, so wie NetBeans es für Projekte anlegt.
package zuul;

/**
 * Objekte dieser Klasse halten Informationen über Befehle,
 * die der Benutzer eingegeben hat. Ein Befehl besteht momentan
 * aus zwei Zeichenketten: einem Befehlswort und einem zweiten Wort.
 * Bei einem unbekannten Befehlswort ist das Befehlswort null.
 * Besteht der Befehl nur aus einem Wort, ist das zweite Wort null.
 *
 * @author  Michael Kölling und David J. Barnes
 * @version 2008.03.30
 */
// Klassendeklaration: Ein Objekt der Klasse Befehl speichert EINEN eingegebenen Befehl.
class Befehl
{
    // Attribut befehlswort: das erste Wort, z.B. "go" (private = Kapselung).
    private String befehlswort;
    // Attribut zweitesWort: das zweite Wort, z.B. "east".
    private String zweitesWort;

    /**
     * Erzeuge ein Befehlsobjekt. Beide Wörter dürfen null sein.
     * @param erstesWort  Das erste Wort des Befehls (null = unbekannter Befehl).
     * @param zweitesWort Das zweite Wort des Befehls.
     */
    // Konstruktor mit zwei Parametern vom Typ String.
    public Befehl(String erstesWort, String zweitesWort)
    {
        // Der Parameter erstesWort wird im Attribut befehlswort gespeichert.
        befehlswort = erstesWort;
        // this.zweitesWort = Attribut; zweitesWort = Parameter (gleicher Name, daher "this").
        this.zweitesWort = zweitesWort;
    }

    /**
     * @return Das Befehlswort (null, wenn der Befehl nicht verstanden wurde).
     */
    // Getter: Rückgabewert ist der Wert des Attributs befehlswort.
    public String gibBefehlswort()
    {
        return befehlswort;
    }

    /**
     * @return Das zweite Wort dieses Befehls oder null.
     */
    // Getter: Rückgabewert ist der Wert des Attributs zweitesWort.
    public String gibZweitesWort()
    {
        return zweitesWort;
    }

    /**
     * @return true, wenn dieser Befehl nicht verstanden wurde.
     */
    // Methode mit Rückgabewert boolean: true, wenn kein gültiges Befehlswort vorhanden ist.
    public boolean istUnbekannt()
    {
        // Der Vergleich == null ergibt direkt true oder false.
        return (befehlswort == null);
    }

    /**
     * @return true, wenn dieser Befehl ein zweites Wort hat.
     */
    // Methode mit Rückgabewert boolean: true, wenn ein zweites Wort eingegeben wurde.
    public boolean hatZweitesWort()
    {
        // != bedeutet "ungleich": true, wenn zweitesWort nicht null ist.
        return (zweitesWort != null);
    }
}
