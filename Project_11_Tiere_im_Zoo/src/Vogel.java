// Die Klasse Vogel erbt von der Tierklasse und implementiert eine spezifische Lautäußerung für den Vogel
public class Vogel extends Tier {

    // Konstruktor der Vogelklasse
    public Vogel(String Name, int Alter, String Farbe, double Gewicht) {
        super(Name, Alter, Farbe, Gewicht); // Ruft den Konstruktor der Elternklasse Tier auf
    }

    // Überschreibt die lautGeben-Methode, um den Vogelruf auszugeben
    @Override
    public void lautGeben() {
        System.out.println("Der Vogel sagt: EEEII");
    }
}
