import java.util.ArrayList;

// Abstrakte Klasse Fahrzeug, die als Basisklasse für alle Fahrzeuge dient
public abstract class Fahrzeug implements Antrieb {

    // Gemeinsame Eigenschaften für alle Fahrzeuge
    String Marke;
    String Modell;
    int Baujahr;

    // Abstrakte Methode, die von den Unterklassen implementiert werden muss
    public abstract void zeigeDetails();

    // Gemeinsame Methode zum Starten des Fahrzeugs, die in allen Fahrzeugen gleich ist
    public void starteFahrzeug() {
        System.out.println("Das Fahrzeug startet.\n");
    }

    // Konstruktor der abstrakten Fahrzeugklasse, um die grundlegenden Eigenschaften eines Fahrzeugs zu initialisieren
    public Fahrzeug(String MarkeCon, String ModellCon, int BaujahrCon) {
        this.Marke = MarkeCon;
        this.Modell = ModellCon;
        this.Baujahr = BaujahrCon;
    }

    public static void main(String[] args) {

        /*
        // Auskommentierter Code für manuelles Erstellen von Fahrzeugobjekten
        Fahrzeug myObjAuto = new Auto("BMW", "3er", 1956, 5);
        Fahrzeug myObjMotorrad = new Motorrad("Mercedes", "SSA", 1976, 2);

        // Aufruf der Methoden für jedes Fahrzeug
        myObjAuto.zeigeDetails();
        myObjAuto.starteFahrzeug();

        myObjMotorrad.zeigeDetails();
        myObjMotorrad.starteFahrzeug();
        */

        // Liste, die Fahrzeuge speichert
        ArrayList<Fahrzeug> fahrzeuge = new ArrayList<>();

        // Hinzufügen von Fahrzeugen (Auto und Motorrad) zur Liste
        fahrzeuge.add(new Auto("BMW", "3er", 1956, 5));
        fahrzeuge.add(new Motorrad("Mercedes", "SSA", 1976, 2));

        // Durchlaufen der Liste und Aufruf der Methoden für jedes Fahrzeug
        for (Fahrzeug f : fahrzeuge) {
            f.zeigeDetails();  // Details des Fahrzeugs anzeigen
            f.starteFahrzeug(); // Fahrzeug starten
        }

    }

}