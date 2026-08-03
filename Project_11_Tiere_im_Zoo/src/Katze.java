// Die Klasse Katze erbt von der Tierklasse und implementiert eine spezifische Lautäußerung für die Katze
public class Katze extends Tier {

    // Konstruktor der Katzenklasse
    public Katze(String Name, int Alter, String Farbe, double Gewicht) {
        super(Name, Alter, Farbe, Gewicht); // Ruft den Konstruktor der Elternklasse Tier auf
    }

    // Überschreibt die lautGeben-Methode, um den Katzenlaut auszugeben
    @Override
    public void lautGeben() {
        System.out.println("Die Katze sagt: miao miao.");
    }
}
