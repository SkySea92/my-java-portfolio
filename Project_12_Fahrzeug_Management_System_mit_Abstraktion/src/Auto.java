// Unterklasse Auto, die von der abstrakten Fahrzeugklasse erbt
class Auto extends Fahrzeug {

    // Eigenschaft für die Anzahl der Sitze im Auto
    int anzahlSitze;

    // Konstruktor für Auto, der auch die Eigenschaften der Basisklasse initialisiert
    public Auto(String MarkeCon, String ModellCon, int BaujahrCon, int anzahlSitzeCon) {
        super(MarkeCon, ModellCon, BaujahrCon);
        this.anzahlSitze = anzahlSitzeCon;
    }

    // Implementierung der Methode aus dem Antrieb-Interface
    @Override
    public String getAntriebsart() {
        return "Benzin"; // Auto nutzt Benzin als Antriebsart
    }

    // Implementierung der abstrakten Methode zeigeDetails aus der Fahrzeugklasse
    @Override
    public void zeigeDetails() {
        System.out.println("Fahrzeug: " + Marke + " " + Modell + ", Baujahr: " + Baujahr);
        System.out.println("Antriebsart: " + getAntriebsart());
        System.out.println("Das Auto hat: " + anzahlSitze + " Sitze zur Verfügung.");
    }

}