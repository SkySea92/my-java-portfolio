// Unterklasse Motorrad, die von der abstrakten Fahrzeugklasse erbt
class Motorrad extends Fahrzeug {

    // Eigenschaft für die Anzahl der Zylinder im Motorrad
    int zylinder;

    // Konstruktor für Motorrad, der auch die Eigenschaften der Basisklasse initialisiert
    public Motorrad(String MarkeCon, String ModellCon, int BaujahrCon, int zylinderCon) {
        super(MarkeCon, ModellCon, BaujahrCon);
        this.zylinder = zylinderCon;
    }

    // Implementierung der Methode aus dem Antrieb-Interface
    @Override
    public String getAntriebsart() {
        return "Diesel"; // Motorrad nutzt Diesel als Antriebsart
    }

    // Implementierung der abstrakten Methode zeigeDetails aus der Fahrzeugklasse
    @Override
    public void zeigeDetails() {
        System.out.println("Fahrzeug: " + Marke + " " + Modell + ", Baujahr: " + Baujahr);
        System.out.println("Antriebsart: " + getAntriebsart());
        System.out.println("Das Motorrad hat: " + zylinder + " Zylinder.");
    }

}