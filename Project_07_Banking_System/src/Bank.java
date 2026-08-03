import java.util.ArrayList;

public class Bank {

    // Statische Liste von Bankkonten
    // diese Liste speichert alle Bankkonten der Bank
    public static ArrayList<BankKonto> Liste_der_BankKonten = new ArrayList<>();

    // Methode, um ein neues Konto zur Bank hinzuzufügen
    public void addKonto(BankKonto neuesKonto) { //z.B (konto 1)
        Liste_der_BankKonten.add(neuesKonto);  // Fügt das neue Konto zur Liste hinzu
    }

    // Methode zum Löschen eines Kontos
    public void loescheKonto(int kontonummer) {
        BankKonto kontoZumLoeschen = findeKonto(kontonummer);  // Sucht das Konto mit der angegebenen Kontonummer
        if (kontoZumLoeschen != null) {  // Wenn das Konto gefunden wurde
            Liste_der_BankKonten.remove(kontoZumLoeschen);  // Entfernt das Konto aus der Liste
            System.out.println("Konto mit Kontonummer " + kontonummer + " wurde erfolgreich gelöscht.");
        } else {
            System.out.println("Konto mit Kontonummer " + kontonummer + " existiert nicht.");
        }
    }

    // Methode zum Ausdrucken aller Konten
    public void printAlleKonten() {
        if (Liste_der_BankKonten.isEmpty()) {
            System.out.println("Es gibt derzeit keine Konten.");  // Wenn keine Konten existieren
        } else {
            for (BankKonto konto : Liste_der_BankKonten) {
                System.out.println(konto.printKontoDetails());  // Gibt die Details jedes Kontos aus
            }
        }
    }

    // Methode zum Finden eines Kontos anhand der Kontonummer
    public BankKonto findeKonto(int kontonummer) {
        for (BankKonto konto : Liste_der_BankKonten) {  // Schleife durch alle Konten
            if (konto.getKontonummer().equals(kontonummer)) {  // Wenn das Konto mit der gesuchten Nummer gefunden wird
                return konto;  // Gibt das gefundene Konto zurück
            }
        }
        return null;  // Wenn kein Konto gefunden wurde, gibt null zurück
    }

    // Methode zum Einzahlen auf ein Konto
    public void bankEinzahlen(int kontonummer, double betrag) {
        BankKonto konto = findeKonto(kontonummer);  // Sucht das Konto
        if (konto != null) {  // Wenn das Konto gefunden wurde
            konto.kontoEinzahlung(betrag);  // Führt die Einzahlung durch
            System.out.println("Einzahlen von " + betrag + " Euro auf das Konto mit Kontonummer " + kontonummer + " erfolgreich durchgeführt.");
        } else {
            System.out.println("Konto mit Kontonummer " + kontonummer + " existiert nicht.");
        }

        System.out.println("Ihr jetziger Kontostand nach der Einzahlung lautet: " + konto.getKontostand());
    }

    // Methode zum Abheben von einem Konto
    public void bankAbhebung(int kontonummer, double betrag) {
        BankKonto konto = findeKonto(kontonummer);  // Sucht das Konto
        if (konto != null) {  // Wenn das Konto gefunden wurde
            konto.kontoAbheben(betrag);  // Führt die Abhebung durch
            System.out.println("Abheben von " + betrag + " Euro von dem Konto mit Kontonummer " + kontonummer + " erfolgreich durchgeführt.");
        } else {
            System.out.println("Konto mit Kontonummer " + kontonummer + " existiert nicht.");
        }

        System.out.println("Ihr jetziger Kontostand nach der Abhebung lautet: " + konto.getKontostand());
    }

    // Methode zum Anzeigen des Kontostands eines Kontos
    public void kontostandAnzeigen(int kontonummer) {
        BankKonto konto = findeKonto(kontonummer);  // Sucht das Konto
        if (konto != null) {  // Wenn das Konto gefunden wurde
            System.out.println("Aktueller Kontostand von Konto mit Kontonummer " + kontonummer + ": " + konto.getKontostand() + " Euro");
        } else {
            System.out.println("Konto mit Kontonummer " + kontonummer + " existiert nicht.");
        }
    }

    public static void main(String[] args) {
        Bank myObjBank = new Bank(); // Erstellt ein neues Bankobjekt

        // Füge manuell Bankkonten hinzu
        BankKonto konto1 = new BankKonto(1, "Gökdeniz", 3333.33); // Erstellt ein Konto mit Kontonummer 1
        BankKonto konto2 = new BankKonto(2, "Alaiddin", 4444); // Erstellt ein Konto mit Kontonummer 2
        BankKonto konto3 = new BankKonto(3, "Semiha", 5555.55); // Erstellt ein Konto mit Kontonummer 3
        BankKonto konto4 = new BankKonto(4, "TestPerson", 10000); // Erstellt ein Konto mit Kontonummer 4

        // Füge Konten zur Bank hinzu
        myObjBank.addKonto(konto1); // Fügt Konto 1 zur Bank hinzu
        myObjBank.addKonto(konto2); // Fügt Konto 2 zur Bank hinzu
        myObjBank.addKonto(konto3); // Fügt Konto 3 zur Bank hinzu
        myObjBank.addKonto(konto4); // Fügt Konto 4 zur Bank hinzu

        // Teste Einzahlung, Abhebung und Anzeige des Kontostands
        myObjBank.bankEinzahlen(1, 1000.50); // Einzahlung von 1000.50 Euro auf Konto 1
        myObjBank.bankAbhebung(1, 600); // Abhebung von 600 Euro von Konto 1
        myObjBank.kontostandAnzeigen(1); // Zeigt den aktuellen Kontostand von Konto 1 an

        // Lösche ein Konto
        myObjBank.loescheKonto(4); // Löscht Konto 4

        // Drucke alle verbleibenden Konten
        myObjBank.printAlleKonten(); // Gibt die Details aller noch vorhandenen Konten aus

        // Änderungen am Kontoinhaber und Kontostand
        konto1.getInhaberName(); // Ruft den Namen des Kontoinhabers ab (keine Ausgabe)
        konto1.setInhaberName("G.K"); // Ändert den Namen des Kontoinhabers zu "G.K"
        System.out.println("Neuer Inhabername: " + konto1.getInhaberName()); // Gibt den neuen Inhabernamen aus

        konto1.kontoEinzahlung(1000.50); // Einzahlung von 1000.50 Euro auf Konto 1
        System.out.println("Kontostand nach Einzahlung: " + konto1.getKontostand()); // Gibt den Kontostand nach Einzahlung aus

        konto1.kontoAbheben(600); // Abhebung von 600 Euro von Konto 1
        System.out.println("Kontostand nach Abhebung: " + konto1.getKontostand()); // Gibt den Kontostand nach Abhebung aus

        System.out.println("Kontodetails: " + konto1.printKontoDetails()); // Gibt die Kontodetails von Konto 1 aus

        // Suche nach einem Konto
        BankKonto gefundenesKonto = myObjBank.findeKonto(1); // Sucht Konto 1
        if (gefundenesKonto != null) {
            System.out.println("Gefundenes Konto: " + gefundenesKonto.getInhaberName()); // Gibt den Inhaber des gefundenen Kontos aus
        } else {
            System.out.println("Konto nicht gefunden."); // Gibt eine Fehlermeldung aus, wenn das Konto nicht gefunden wurde
        }
    }
}
