// Die Klasse Hund erbt von der Tierklasse und implementiert eine spezifische Lautäußerung für den Hund
public class Hund extends Tier {

    // Konstruktor der Hundeklasse
    public Hund(String Name, int Alter, String Farbe, double Gewicht) {
        super(Name, Alter, Farbe, Gewicht); // Ruft den Konstruktor der Elternklasse Tier auf
    }

    // Überschreibt die lautGeben-Methode, um den Hundelaut auszugeben
    @Override
    public void lautGeben() {
        System.out.println("Der Hund sagt: Wuff Wuff.");
    }
}
