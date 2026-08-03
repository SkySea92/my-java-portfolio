public class BankKonto {

    // Privat variablen, die die Kontodaten speichern
    private Integer kontonummer;      // Speichert die Kontonummer als Integer
    private String inhaberName;       // Speichert den Namen des Kontoinhabers als String
    private double kontostand;        // Speichert den Kontostand als double

    // Konstruktor zum Erstellen eines neuen Bankkontos
    // die Parameter sind die Kontonummer, der Name des Inhabers und der Anfangsbetrag
    public BankKonto (Integer kontonummer, String inhaberName, double kontostand) {
        this.kontonummer = kontonummer;  // Setzt die Kontonummer auf den übergebenen Wert
        this.inhaberName = inhaberName;  // Setzt den Namen des Inhabers
        this.kontostand = kontostand;    // Setzt den Anfangsbetrag auf den übergebenen Wert
    }

    // Getter-Methode für die Kontonummer
    Integer getKontonummer() {
        return kontonummer;  // Gibt die Kontonummer zurück
    }

    // Getter-Methode für den Namen des Inhabers
    String getInhaberName() {
        return inhaberName;  // Gibt den Namen des Inhabers zurück
    }

    // Getter-Methode für den Kontostand
    double getKontostand() {
        return kontostand;  // Gibt den aktuellen Kontostand zurück
    }

    // Setter-Methode zum Ändern des Namens des Kontoinhabers
    void setInhaberName(String neuerName) {
        this.inhaberName = neuerName;  // Setzt den neuen Namen des Inhabers
    }

    // Methode zum Einzahlen auf das Konto
    public void kontoEinzahlung(double betrag) {
        kontostand += betrag;  // Erhöht den Kontostand um den eingegebenen Betrag
    }

    // Methode zum Abheben vom Konto
    public void kontoAbheben(double betrag) {
        if (betrag > kontostand) {
            System.out.println("Abhebung nicht möglich: Nicht genügend Guthaben.");  // Fehler, wenn der Betrag größer ist als das Guthaben
        } else {
            kontostand -= betrag;  // Reduziert den Kontostand um den abgehobenen Betrag
        }
    }

    // Gibt eine formatierte Zeichenkette zurück, die die Kontodaten enthält
    public String printKontoDetails() {
        return "\nKontonummer: " + kontonummer + "\n" +
                "Inhaber: " + inhaberName + "\n" +
                "Kontostand: " + kontostand + " Euro\n";  // Gibt alle Kontodaten in einem lesbaren Format aus
    }

    // C_Classes_Excercises.Java_Exceptions.Excercise_1.C_Classes_Excercises.Java_Exceptions.Excercise_2.Main-Methode (zu Demonstrationszwecken)
    public static void main(String[] args) {
        System.out.println("Hello world!");  // Nur zu Demonstrationszwecken
    }
}
