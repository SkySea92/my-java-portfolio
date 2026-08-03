import java.util.ArrayList;

// Die abstrakte Tierklasse definiert die allgemeinen Eigenschaften und Methoden, die alle Tiere gemeinsam haben.
public class Tier {

    // Eigenschaften der Tierklasse
    String Name;  // Name des Tieres
    int Alter;    // Alter des Tieres
    String Farbe; // Farbe des Tieres
    double Gewicht; // Gewicht des Tieres

    // Konstruktor der Klasse Tier, um die Eigenschaften eines Tieres zu initialisieren
    public Tier(String NameKonstruktor, int AlterKonstruktor, String FarbeKonstruktor, double GewichtKonstruktor) {
        this.Name = NameKonstruktor;       // Setzt den Namen des Tieres
        this.Alter = AlterKonstruktor;     // Setzt das Alter des Tieres
        this.Farbe = FarbeKonstruktor;     // Setzt die Farbe des Tieres
        this.Gewicht = GewichtKonstruktor; // Setzt das Gewicht des Tieres
    }

    // Diese Methode gibt ein allgemeines Geräusch für ein Tier aus
    public void lautGeben() {
        System.out.println("Dieses Tier macht ein Geräusch.");
    }

    // Diese Methode gibt eine detaillierte Information über das Tier zurück
    public String zeigeInfo() {
        return "Name: " + Name + ", Alter: " + Alter + ", Farbe: " + Farbe + ", Gewicht: " + Gewicht;
    }

    // Hauptmethode, in der verschiedene Tiere erstellt und verarbeitet werden
    public static void main(String[] args) {

        // Erstellen von Tier-Objekten
        Tier myObjTier = new Tier("Löwe", 10, "Gelb", 133.5);
        Tier myObjHund = new Hund("Bello", 5, "Schwarz", 34.5); // Hund erstellen
        Tier myObjKatze = new Katze("May", 3, "Weiß", 12);      // Katze erstellen
        Tier myObjVogel = new Vogel("Ray", 6, "Braun", 12.7);    // Vogel erstellen

        // Liste von Tieren, die verschiedene Tierobjekte speichert
        ArrayList<Tier> tierListe = new ArrayList<>();

        // Hinzufügen der Tierobjekte zur Liste
        tierListe.add(myObjTier);
        tierListe.add(myObjHund);
        tierListe.add(myObjKatze);
        tierListe.add(myObjVogel);

        // Iteration durch die Liste und Ausgabe der Details der Tiere
        for (Tier tier : tierListe) {
            tier.lautGeben();            // Ruft lautGeben auf, abhängig vom Tier
            System.out.println(tier.zeigeInfo()); // Zeigt die Informationen des Tieres
        }

        /*
        // Auskommentierter Code zur manuellen Erstellung und Interaktion mit Tieren
        myObjTier.lautGeben();
        myObjHund.lautGeben();
        myObjKatze.lautGeben();
        myObjVogel.lautGeben();

        System.out.println(myObjTier.zeigeInfo());
        System.out.println(myObjHund.zeigeInfo());
        System.out.println(myObjKatze.zeigeInfo());
        System.out.println(myObjVogel.zeigeInfo());
        */
    }
}
