// Übung 01.12.: Alle Klassen liegen jetzt im Paket (package) zuul, so wie NetBeans es für Projekte anlegt.
package zuul;

/**
 *  Dies ist die Hauptklasse der Anwendung "Die Welt von Zuul".
 *  "Die Welt von Zuul" ist ein sehr einfaches, textbasiertes
 *  Adventure-Game. Ein Spieler kann sich in einer Umgebung bewegen.
 *
 *  Zum Spielen muss eine Instanz dieser Klasse erzeugt werden und
 *  an ihr die Methode "spielen" aufgerufen werden. Übung 01.12.: Das macht jetzt die Klasse GUI;
 *  Spiel gibt selbst nichts mehr aus, sondern liefert Texte (Strings) zurück.
 *
 * @author  Alp Uçar (überarbeitet: Aufgabenblätter Klassenentwurf 2, 3 und 4, Übung 01.12.2026 GUI)
 * @version 01.12.2026
 */
// Klassendeklaration: Spiel ist die Hauptklasse. Sie steuert das gesamte Spiel.
class Spiel
{
    // Attribut parser vom Typ Parser: liest die Eingaben des Spielers ein.
    // private = von außen nicht direkt zugreifbar (Kapselung).
    private Parser parser;
    // Attribut aktuellerRaum vom Typ Raum: speichert eine Referenz auf den Raum, in dem der Spieler gerade ist.
    private Raum aktuellerRaum;
    // Übung 01.12.: Neues Attribut beendet vom Typ boolean (Wahrheitswert).
    // Es merkt sich, ob der Spieler "quit" eingegeben hat. Die GUI fragt es mit istBeendet() ab,
    // weil verarbeiteBefehl() jetzt einen String statt eines boolean zurückgibt.
    private boolean beendet;
    // Blatt 5: Neues Attribut spieler vom Typ Spieler. Das Spiel besitzt genau einen Spieler (Spiel 1 --- 1 Spieler);
    // der Spieler trägt die aufgenommenen Gegenstände in seinem Rucksack.
    private Spieler spieler;

    /**
     * Erzeuge ein Spiel und initialisiere die interne Raumkarte.
     */
    // Konstruktor: wird bei "new Spiel()" aufgerufen; hat keine Parameter.
    public Spiel()
    {
        // Aufruf der privaten Methode raeumeAnlegen(): erzeugt alle Räume und ihre Ausgänge.
        raeumeAnlegen();
        // Ein neues Parser-Objekt wird erzeugt (Instanziierung) und im Attribut parser gespeichert.
        parser = new Parser();
        // Blatt 5: Ein Spieler-Objekt wird erzeugt (Konstruktor Spieler(String) mit dem Parameter "Alp").
        spieler = new Spieler("Alp");
        // Übung 01.12.: Das Spiel läuft noch (Attribut beendet = false).
        beendet = false;
    }

    /**
     * Erzeuge alle Räume und verbinde ihre Ausgänge miteinander.
     */
    // private Methode: nur innerhalb der Klasse Spiel aufrufbar; void = kein Rückgabewert.
    private void raeumeAnlegen()
    {
        // Deklaration von sechs lokalen Variablen vom Typ Raum (noch ohne Objekte).
        Raum draussen, hoersaal, cafeteria, labor, buero, keller;

        // Sechs Raum-Objekte werden mit new erzeugt; dabei wird der Konstruktor Raum(String) aufgerufen.
        // Der String-Parameter ist jeweils die Beschreibung des Raums.
        draussen = new Raum("vor dem Haupteingang der Universit\u00e4t");
        hoersaal = new Raum("in einem Vorlesungssaal");
        cafeteria = new Raum("in der Cafeteria der Uni");
        labor = new Raum("in einem Rechnerraum");
        buero = new Raum("im Verwaltungsb\u00fcro der Informatik");
        // Neuer Raum für die neuen Richtungen up/down (Aufgabenblatt 2).
        keller = new Raum("im Keller unter dem Rechnerraum");

        // Aufgabe 3.4: Die Ausgänge werden einzeln mit der Methode setzeAusgang(richtung, raum) gesetzt.
        // Pro Ausgang ein Methodenaufruf; nicht vorhandene Ausgänge werden einfach weggelassen (kein null mehr).
        // Von draussen geht es nach Osten in den Hörsaal ...
        draussen.setzeAusgang("east", hoersaal);
        // ... nach Süden ins Labor ...
        draussen.setzeAusgang("south", labor);
        // ... und nach Westen in die Cafeteria.
        draussen.setzeAusgang("west", cafeteria);

        // Vom Hörsaal geht es nach Westen zurück nach draussen.
        hoersaal.setzeAusgang("west", draussen);

        // Von der Cafeteria geht es nach Osten zurück nach draussen.
        cafeteria.setzeAusgang("east", draussen);

        // Vom Labor geht es nach Norden nach draussen ...
        labor.setzeAusgang("north", draussen);
        // ... nach Osten ins Büro ...
        labor.setzeAusgang("east", buero);
        // ... und mit der neuen Richtung "down" nach unten in den Keller.
        labor.setzeAusgang("down", keller);

        // Vom Büro geht es nach Westen zurück ins Labor.
        buero.setzeAusgang("west", labor);

        // Vom Keller geht es mit der neuen Richtung "up" nach oben ins Labor.
        keller.setzeAusgang("up", labor);

        // Blatt 4, Aufgabe 4: Gegenstände erzeugen und in die Räume legen.
        // Spiel ERZEUGT die Gegenstand-Objekte nur (new + Konstruktor Gegenstand(String, int)).
        // Danach gehören sie zum Raum (Assoziation Raum 1 --- 0..* Gegenstand); Spiel merkt sie sich nicht.
        // Methodenaufruf gegenstandAblegen(name, gegenstand): Parameter 1 = Schlüssel, Parameter 2 = Objekt.
        hoersaal.gegenstandAblegen("buch", new Gegenstand("ein dickes Informatik-Buch", 2));
        // In die Cafeteria kommt eine Kaffeetasse (Gewicht 1).
        cafeteria.gegenstandAblegen("kaffeetasse", new Gegenstand("eine volle Kaffeetasse", 1));
        // Ins Labor kommt ein Laptop (Gewicht 3).
        labor.gegenstandAblegen("laptop", new Gegenstand("ein alter Laptop", 3));
        // Ins Büro kommen zwei Gegenstände: Ein Raum kann also mehrere Gegenstände haben (0..*).
        buero.gegenstandAblegen("akte", new Gegenstand("eine Akte mit Klausuren", 1));
        // Zweiter Gegenstand im Büro: eine Pflanze (Gewicht 5).
        buero.gegenstandAblegen("pflanze", new Gegenstand("eine Zimmerpflanze", 5));
        // draussen und keller bekommen keine Gegenstände (ihre HashMap bleibt leer).

        // Startraum: Das Attribut aktuellerRaum zeigt auf das Objekt draussen.
        aktuellerRaum = draussen;
    }

    /**
     * Starte das Spiel und liefere den Begrüßungstext.
     * Übung 01.12.: Die Methode hat keine Schleife und keine Konsolenausgabe mehr.
     * Die GUI ruft spielen() beim Klick auf "Spiel starten" auf und zeigt den Text an.
     * @return Der Begrüßungstext inklusive Beschreibung des Startraums.
     */
    // public Methode spielen() (entspricht play() auf dem Übungsblatt): von außen aufrufbar, jetzt mit Rückgabewert String.
    // Übung 01.12.: ALT: public void spielen() mit while-Schleife, die liefereBefehl() aufrief,
    // und System.out.println("Danke ..."). NEU: Die Schleife entfällt, weil jetzt jeder ENTER im Textfeld
    // die Methode ausfuehren() einmal aufruft (ereignisorientierte Programmierung).
    public String spielen()
    {
        // Übung 01.12.: Beim (Neu-)Start ist das Spiel nicht beendet.
        beendet = false;
        // Übung 01.12.: Der Begrüßungstext (Rückgabewert der Methode) wird direkt weitergegeben.
        return gibWillkommenstext();
    }

    /**
     * Übung 01.12.: Führe einen eingegebenen Befehl aus und liefere die Ausgabe als Text.
     * @param befehl Der Text aus dem Textfeld der GUI, z.B. "go east".
     * @return Der Text, den die GUI in der TextArea anzeigt.
     */
    // NEUE Methode ausfuehren (genau nach der Vorlage auf dem Übungsblatt).
    // Parameter befehl (String): die Eingabezeile. Rückgabewert (String): die Antwort des Spiels.
    public String ausfuehren(String befehl)
    {
        // Lokale Variable ausgabe: sammelt den Antworttext, Startwert "" (leerer String).
        String ausgabe = "";
        // Der Parser zerlegt den String in ein Befehl-Objekt (ALT: liefereBefehl() las selbst von der Konsole).
        // Auf dem Übungsblatt heißt die Variable "command" und die Methode getCommand(befehl).
        Befehl command = parser.liefereBefehl(befehl);
        // verarbeiteBefehl (processCommand auf dem Blatt) führt den Befehl aus und liefert den Text zurück.
        ausgabe = verarbeiteBefehl(command);
        // Rückgabe an die GUI, die den Text mit append() in die TextArea schreibt.
        return ausgabe;
    }

    /**
     * Übung 01.12.: Liefere, ob das Spiel mit "quit" beendet wurde.
     * @return true, wenn das Spiel beendet ist, sonst false.
     */
    // Neue sondierende Methode (Getter) für das Attribut beendet; die GUI sperrt danach das Textfeld.
    public boolean istBeendet()
    {
        return beendet;
    }

    /**
     * Liefere einen Begrüßungstext für den Spieler.
     */
    // Übung 01.12.: ALT: private void willkommenstextAusgeben() mit System.out.println(...).
    // NEU: private Methode gibWillkommenstext() mit Rückgabewert String; kein System.out mehr.
    private String gibWillkommenstext()
    {
        // Übung 01.12.: Der Text wird mit + zusammengesetzt; \n ist ein Zeilenumbruch.
        // Statt den Ausgabe-Code hier zu wiederholen, wird die Methode gibRauminfo() aufgerufen.
        // So gibt es keine Code-Duplizierung mehr (Aufgabe 2.3).
        return "\n"
             + "Willkommen zu Zuul!\n"
             + "Zuul ist ein neues, unglaublich langweiliges Spiel.\n"
             + "Tippen sie 'help', wenn Sie Hilfe brauchen.\n"
             + "\n"
             + gibRauminfo();
    }

    /**
     * Liefere die Informationen über den aktuellen Raum.
     * Blatt 2, Aufgabe 2.3: eigene Methode gegen Code-Duplizierung.
     * Blatt 3, Aufgabe 3: Der Raum liefert seine komplette Beschreibung selbst.
     */
    // private Methode: bündelt die Rauminformationen an EINER Stelle.
    // Übung 01.12.: ALT: private void rauminfoAusgeben() mit System.out.println. NEU: Rückgabewert String.
    private String gibRauminfo()
    {
        // Blatt 3, Aufgabe 3: Spiel fragt nur noch nach der langen Beschreibung.
        // WIE die Beschreibung aussieht, entscheidet allein die Klasse Raum (lose Kopplung).
        // Übung 01.12.: Der String wird mit return zurückgegeben statt ausgegeben.
        return aktuellerRaum.gibLangeBeschreibung();
    }

    /**
     * Verarbeite einen gegebenen Befehl (führe ihn aus).
     * @param befehl Der zu verarbeitende Befehl.
     * @return Der Ausgabetext zu diesem Befehl.
     */
    // Methode mit Parameter befehl (Typ Befehl) und Rückgabewert vom Typ String (entspricht processCommand).
    // Übung 01.12.: ALT: Rückgabewert boolean (true = Spiel beenden). NEU: String; ob das Spiel zu Ende ist,
    // steht jetzt im Attribut beendet (siehe beenden()).
    private String verarbeiteBefehl(Befehl befehl)
    {
        // Übung 01.12.: Lokale Variable ausgabe (String) ersetzt moechteBeenden (boolean).
        String ausgabe = "";

        // if-Abfrage: Ist der Befehl unbekannt (istUnbekannt() liefert true)?
        if(befehl.istUnbekannt()) {
            // Übung 01.12.: Die Fehlermeldung wird zurückgegeben statt mit System.out.println ausgegeben.
            return "Ich wei\u00df nicht, was Sie meinen...";
        }

        // Das erste Wort des Befehls (z.B. "go") wird in einer lokalen Variable gespeichert.
        String befehlswort = befehl.gibBefehlswort();
        // equals() vergleicht den Inhalt zweier Strings. Bei "help" wird der Hilfetext geliefert.
        // Übung 01.12.: Jede Methode liefert jetzt einen String, der in ausgabe gespeichert wird.
        if (befehlswort.equals("help"))
            ausgabe = gibHilfstext();
        // Bei "go" wird versucht, den Raum zu wechseln; das Befehl-Objekt wird als Argument übergeben.
        else if (befehlswort.equals("go"))
            ausgabe = wechsleRaum(befehl);
        // Blatt 3, Aufgabe 5.3 / Blatt 4, Aufgabe 2.2: Wird "look" erkannt, wird die Methode umsehen() aufgerufen.
        else if (befehlswort.equals("look"))
            ausgabe = umsehen();
        // Bei "quit" entscheidet die Methode beenden(), ob wirklich beendet wird.
        // Blatt 5: Neuer Befehl "take": Der Spieler nimmt einen Gegenstand aus dem Raum auf.
        else if (befehlswort.equals("take"))
            ausgabe = nimmAuf(befehl);
        // Blatt 5: Neuer Befehl "inventory": Der Inhalt des Rucksacks wird angezeigt.
        else if (befehlswort.equals("inventory"))
            ausgabe = spieler.getInventarAsString();
        else if (befehlswort.equals("quit")) {
            ausgabe = beenden(befehl);
        }
        // Übung 01.12.: Rückgabewert an ausfuehren(): der Text, der in der TextArea erscheint.
        return ausgabe;
    }

    /**
     * Liefere Hilfsinformationen.
     */
    // Übung 01.12.: ALT: private void hilfstextAusgeben() mit mehreren System.out.println.
    // NEU: private Methode gibHilfstext() mit Rückgabewert String.
    private String gibHilfstext()
    {
        // Übung 01.12.: Der Hilfetext wird mit + und \n (Zeilenumbruch) zu EINEM String zusammengesetzt.
        // Blatt 3, Aufgabe 6 / Blatt 4, Aufgabe 3: Die Liste der Befehle ist nicht fest eingetippt (sonst implizite Kopplung),
        // sondern kommt über das Attribut parser: zeigeBefehle() -> Befehlswoerter.gibAlleBefehleAlsString().
        return "Sie haben sich verlaufen. Sie sind allein.\n"
             + "Sie irren auf dem Unigel\u00e4nde herum.\n"
             + "\n"
             + "Ihnen stehen folgende Befehle zur Verf\u00fcgung:\n"
             + parser.zeigeBefehle();
    }

    /**
     * Blatt 3, Aufgabe 5.2 / Blatt 4, Aufgabe 2.2: "look" wurde eingegeben.
     * Liefert die lange Beschreibung des aktuellen Raums.
     */
    // Private Methode umsehen(): kein Parameter. Übung 01.12.: Rückgabewert String statt void.
    private String umsehen()
    {
        // Die lange Raumbeschreibung (Beschreibung + Ausgänge + Gegenstände) wird zurückgegeben.
        // Übung 01.12.: ALT: System.out.println(aktuellerRaum.gibLangeBeschreibung()); NEU: return.
        return aktuellerRaum.gibLangeBeschreibung();
    }

    /**
     * Blatt 5, Aufgabe 3: "take <name>" wurde eingegeben. Der Spieler versucht, einen Gegenstand
     * aus dem aktuellen Raum in seinen Rucksack zu legen.
     * @param befehl Der Befehl; sein zweites Wort ist der Name des Gegenstands.
     * @return Eine Meldung über Erfolg oder Misserfolg.
     */
    // Blatt 5: Neue private Methode nimmAuf mit Parameter befehl und Rückgabewert String (wie wechsleRaum).
    // Sie setzt den Anwendungsfall "Gegenstand aufnehmen" um (siehe Dokumentation).
    private String nimmAuf(Befehl befehl)
    {
        // Ausnahme: Ohne zweites Wort (nur "take") wissen wir nicht, was gemeint ist.
        if(!befehl.hatZweitesWort()) {
            return "Was m\u00f6chten Sie nehmen?";
        }
        // Das zweite Wort ist der Name des Gegenstands, z.B. "buch" (Schlüssel der HashMap im Raum).
        String name = befehl.gibZweitesWort();
        // Gegenstand im Raum suchen: gibGegenstand() liefert das Objekt oder null (ohne es zu entfernen!).
        Gegenstand gegenstand = aktuellerRaum.gibGegenstand(name);
        // Ausnahme: Es gibt keinen Gegenstand mit diesem Namen in diesem Raum.
        if (gegenstand == null) {
            return "Hier gibt es keinen Gegenstand '" + name + "'.";
        }
        // Der Spieler versucht, den Gegenstand aufzunehmen. fuegeHinzu prüft intern die Kraft (pruefeObKraft).
        if (spieler.fuegeHinzu(gegenstand)) {
            // Erfolg: Erst jetzt wird der Gegenstand aus dem Raum entfernt (sonst ginge er bei "zu schwer" verloren).
            aktuellerRaum.entferneGegenstand(name);
            return "Sie haben '" + name + "' aufgenommen: " + gegenstand.gibLangeBeschreibung();
        }
        // Misserfolg: fuegeHinzu hat false geliefert, der Gegenstand bleibt im Raum liegen.
        return "Der Gegenstand '" + name + "' ist zu schwer. Ihre Kraft reicht nicht mehr aus.";
    }

    /**
     * Versuche, den Raum zu wechseln. Wenn es einen Ausgang gibt,
     * wechsele in den neuen Raum, ansonsten liefere eine Fehlermeldung.
     * @return Die Raumbeschreibung des neuen Raums oder eine Fehlermeldung.
     */
    // Methode mit Parameter befehl. Übung 01.12.: Rückgabewert String statt void.
    private String wechsleRaum(Befehl befehl)
    {
        // Hat der Befehl kein zweites Wort (z.B. nur "go"), wissen wir nicht, wohin.
        if(!befehl.hatZweitesWort()) {
            // Übung 01.12.: return mit Text statt System.out.println + leerem return.
            return "Wohin m\u00f6chten Sie gehen?";
        }

        // Das zweite Wort (die Richtung, z.B. "east" oder "down") wird gespeichert.
        String richtung = befehl.gibZweitesWort();

        // Aufgabe 2.2: Wir fragen den Raum mit gibAusgang(richtung) nach dem Nachbarraum,
        // statt direkt auf seine Attribute zuzugreifen. Die vielen if-Abfragen entfallen (lose Kopplung).
        Raum naechsterRaum = aktuellerRaum.gibAusgang(richtung);

        // Liefert gibAusgang null, gibt es in dieser Richtung keinen Ausgang.
        if (naechsterRaum == null) {
            // Übung 01.12.: Fehlermeldung als Rückgabewert.
            return "Dort ist keine T\u00fcr!";
        }
        // sonst (else): Es gibt einen Ausgang.
        else {
            // Der Spieler wechselt: aktuellerRaum verweist jetzt auf den neuen Raum.
            aktuellerRaum = naechsterRaum;
            // Übung 01.12.: Beschreibung und Ausgänge des neuen Raums werden zurückgegeben (wiederverwendete Methode).
            return gibRauminfo();
        }
    }

    /**
     * "quit" wurde eingegeben. Überprüfe den Rest des Befehls,
     * ob das Spiel wirklich beendet werden soll.
     * @return Der Ausgabetext (Abschied oder Rückfrage).
     */
    // Methode mit Parameter befehl. Übung 01.12.: Rückgabewert String statt boolean.
    private String beenden(Befehl befehl)
    {
        // Steht hinter "quit" noch ein Wort (z.B. "quit game"), wird nicht beendet.
        if(befehl.hatZweitesWort()) {
            // Übung 01.12.: Rückfrage als Text; beendet bleibt false = weiterspielen.
            return "Was soll beendet werden?";
        }
        else {
            // Übung 01.12.: ALT: return true. NEU: Das Attribut beendet wird auf true gesetzt (die GUI sperrt dann die Eingabe)
            // und der Abschiedstext (früher in spielen()) wird zurückgegeben.
            beendet = true;
            return "Danke f\u00fcr dieses Spiel. Auf Wiedersehen.";
        }
    }
}
