import java.util.InputMismatchException;
import java.util.Scanner;

public class Ratespiel {

    // Globale Variablen zur Speicherung der Zufallszahl und der Benutzereingabe
    static int randomNum = 0;
    static int UserNum = 0;

    public static void main(String[] args) {
        // Erzeugung eines Scanner-Objekts für die Benutzereingaben
        Scanner scanner = new Scanner(System.in);

        // Variable zur Steuerung der Schleife, die das Spiel wiederholt
        boolean weiterspielen = true;

        // Schleife, die das Spiel ausführt, solange der Benutzer weiterspielen möchte
        while (weiterspielen) {

            // Generierung einer zufälligen Zahl zwischen 1 und 100
            randomNum = (int)(Math.random() * 100) + 1;

            // Begrüßung und Anweisungen für den Benutzer
            System.out.println("Willkommen zum Ratespiel!\n");
            System.out.println("Ich habe eine Zahl zwischen 1 und 100 gewählt. Kannst du sie erraten?\n");

            // Initialisierung der Zählvariablen für Versuche und Punkte
            int versuch = 0;
            int punkte = 100;
            boolean gewonnen = false;

            // Schleife für die Benutzereingaben bis die Zahl erraten wird
            while (!gewonnen) {
                try {
                    // Aufforderung zur Eingabe einer Zahl
                    System.out.println("Bitte geben Sie eine Zahl ein.");
                    UserNum = scanner.nextInt();

                    // Überprüfung der Benutzereingabe
                    if (UserNum < 1 || UserNum > 100) {
                        // Fehlermeldung bei ungültiger Zahl
                        System.out.println("Deine Zahl ist nicht gültig. Bitte wähle eine Zahl zwischen 1 bis 100\n");
                    } else if (UserNum < randomNum) {
                        // Hinweis, dass die gesuchte Zahl größer ist
                        System.out.println("Die Zahl ist größer. Versuchen Sie es erneut.\n");
                        versuch++; // Erhöhung der Versuchsanzahl
                        punkte -= 10; // Abzug von Punkten
                    } else if (UserNum > randomNum) {
                        // Hinweis, dass die gesuchte Zahl kleiner ist
                        System.out.println("Die Zahl ist kleiner. Versuchen Sie es erneut.\n");
                        versuch++; // Erhöhung der Versuchsanzahl
                        punkte -= 10; // Abzug von Punkten
                    } else {
                        // Erfolgreiche Eingabe
                        versuch++; // Erhöhung der Versuchsanzahl
                        System.out.println("Glückwunsch! Du hast die Zahl " + randomNum + " nach " + versuch + " Versuchen erraten.\n");
                        System.out.println("Deine Punktzahl: " + punkte + " Punkte.\n");
                        gewonnen = true; // Beenden der Schleife bei erfolgreicher Eingabe
                    }

                } catch (InputMismatchException e) {
                    // Fehlerbehandlung bei falscher Eingabe (kein Integer)
                    System.out.println("Ungültige Eingabe. Bitte geben Sie eine Zahl ein und kein Text.\n");
                    scanner.next(); // Konsumieren der fehlerhaften Eingabe
                }
            }

            // Nachfrage, ob der Benutzer noch einmal spielen möchte
            System.out.println("Möchtest du noch einmal spielen? (ja/nein)\n");
            scanner.nextLine(); // Leere Zeile konsumieren, um die Eingabe korrekt zu lesen
            String antwort = scanner.nextLine();

            // Beenden oder Fortsetzen des Spiels basierend auf der Antwort des Benutzers
            if (antwort.equalsIgnoreCase("nein")) {
                weiterspielen = false; // Beenden der Spiele schleife
                System.out.println("Danke fürs Spielen! Bis zum nächsten Mal.");
            }
        }

        // Schließen des Scanners nach Beendigung des Spiels
        scanner.close();
    }
}

/*
        ### Erläuterung der Kommentare:

        - **globale Variablen**: Erklärt die Verwendung der Variablen `randomNum` und `UserNum`.

        - **Scanner-Objekt**: Beschreibt, warum und wie der `Scanner` verwendet wird.

        - **Spiele schleife**: Erklärt den Zweck der Schleife, die das gesamte Spiel steuert.

        - **Zufallszahl**: Erläutert, wie die Zufallszahl generiert wird.

        - **Versuchs- und Punktesystem**: Erklärt die Initialisierung und Verwaltung von Versuchen und Punkten.

        - **Benutzereingaben und Fehlerbehandlung**: Beschreibt, wie Eingaben verarbeitet und Fehler behandelt werden.

        - **Nachfrage zur Wiederholung**: Erklärt die Abfrage, ob der Benutzer erneut spielen möchte.

        - **Abschluss**: Beschreibt das Schließen des `Scanner`-Objekts und das Beenden des Programms.
*/


