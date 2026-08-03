import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Bank myBank = new Bank();  // Erstellt ein Bankobjekt, um alle Bankmethoden zu nutzen
        Scanner scanner = new Scanner(System.in);  // Erstellt einen Scanner, um Benutzereingaben zu lesen
        boolean exit = false;  // Initialisiert eine Variable, um das Programm zu beenden

        // Schleife, die das Menü immer wieder anzeigt, bis der Benutzer das Programm beendet
        while (!exit) {
            System.out.println("\n===== Bank Menü =====");
            System.out.println("1. Neues Konto erstellen");
            System.out.println("2. Kontodetails anzeigen");
            System.out.println("3. Einzahlung vornehmen");
            System.out.println("4. Abhebung vornehmen");
            System.out.println("5. Konto löschen");
            System.out.println("6. Alle Konten anzeigen");
            System.out.println("7. Programm beenden");
            System.out.print("\nBitte wählen Sie eine Option: ");

            int choice = scanner.nextInt();  // Liest die Eingabe des Benutzers

            // Switch-Case-Block für die verschiedenen Menüoptionen
            switch (choice) {
                case 1:
                    // Eingabe für die Erstellung eines neuen Kontos
                    System.out.print("\nKontonummer: ");
                    int kontonummer = scanner.nextInt();  // Liest die Kontonummer
                    scanner.nextLine();  // Liest den Zeilenumbruch nach der Zahl
                    System.out.print("Inhabername: ");
                    String inhaberName = scanner.nextLine();  // Liest den Namen des Inhabers
                    System.out.print("Ersteinlage: ");
                    double ersteinlage = scanner.nextDouble();  // Liest die Ersteinlage
                    scanner.nextLine();

                    BankKonto neuesKonto = new BankKonto(kontonummer, inhaberName, ersteinlage);
                    myBank.addKonto(neuesKonto);  // Fügt das neue Konto zur Bank hinzu
                    System.out.println("Konto erfolgreich erstellt.");
                    break;

                case 2:
                    // Eingabe für die Anzeige von Kontodetails
                    System.out.print("\nKontonummer anzeigen: ");
                    int kontoNr = scanner.nextInt();
                    scanner.nextLine();

                    BankKonto konto = myBank.findeKonto(kontoNr);  // Sucht das Konto
                    if (konto != null) {
                        System.out.println(konto.printKontoDetails());  // Gibt die Kontodetails aus
                    } else {
                        System.out.println("Konto nicht gefunden.");
                    }
                    break;

                case 3:
                    // Eingabe für die Einzahlung
                    System.out.print("\nKontonummer für Einzahlung: ");
                    int kontoEinzahlung = scanner.nextInt();  // Liest die Kontonummer
                    scanner.nextLine();
                    System.out.print("Betrag einzahlen: ");
                    double betragEinzahlen = scanner.nextDouble();  // Liest den Einzahlungsbetrag
                    scanner.nextLine();

                    myBank.bankEinzahlen(kontoEinzahlung, betragEinzahlen);  // Führt die Einzahlung durch
                    break;

                case 4:
                    // Eingabe für die Abhebung
                    System.out.print("\nKontonummer für Abhebung: ");
                    int kontoAbheben = scanner.nextInt();  // Liest die Kontonummer
                    scanner.nextLine();
                    System.out.print("Betrag abheben: ");
                    double betragAbheben = scanner.nextDouble();  // Liest den Abhebungsbetrag
                    scanner.nextLine();

                    myBank.bankAbhebung(kontoAbheben, betragAbheben);  // Führt die Abhebung durch
                    break;

                case 5:
                    // Eingabe zum Löschen eines Kontos
                    System.out.print("\nKontonummer löschen: ");
                    int kontoLoeschen = scanner.nextInt();  // Liest die Kontonummer
                    scanner.nextLine();

                    myBank.loescheKonto(kontoLoeschen);  // Löscht das Konto
                    break;

                case 6:
                    // Alle Konten anzeigen
                    myBank.printAlleKonten();  // Zeigt alle Konten der Bank an
                    break;

                case 7:
                    System.out.println("\nProgramm wird beendet.");  // Gibt eine Nachricht aus, wenn das Programm beendet wird
                    exit = true;  // Setzt exit auf true, um die Schleife zu beenden
                    break;

                default:
                    System.out.println("Ungültige Option. Bitte wählen Sie erneut.");  // Wenn der Benutzer eine ungültige Option wählt
            }
        }
        scanner.close();  // Scanner schließen, um Ressourcen freizugeben
    }
}
