import java.util.InputMismatchException;
import java.util.Scanner;

public class Taschenrechner {

    public static void main(String[] args) {
        // Scanner-Objekt zur Eingabe durch den Benutzer erstellen
        Scanner myObj = new Scanner(System.in);

        int userOptionMenu = 0; // Initialisiere mit einem Standardwert
        double num1 = 0, num2 = 0; // Initialisiere Zahlen mit Standardwerten

        // Endlosschleife, um die Berechnungen durchzuführen, bis eine gültige Eingabe erfolgt
        while (true) {
            try {
                // Menü anzeigen
                System.out.print(
                        """
                        Menü
                        Welche Operation möchten Sie durchführen?
                        
                        1. Addition
                        2. Subtraktion
                        3. Multiplikation
                        4. Division
                        
                        Bitte gebe hier die Zahl ein: """
                );

                // Benutzereingabe für die Auswahl der Operation
                if (myObj.hasNextInt()) {
                    userOptionMenu = myObj.nextInt();

                    // Überprüfen, ob die Eingabe eine gültige Option (1 bis 4) ist
                    if (userOptionMenu < 1 || userOptionMenu > 4) {
                        System.out.println("\nBitte wählen Sie eine gültige Option zwischen 1 und 4.\n");
                        continue; // Schleife neu starten, um eine gültige Eingabe zu erhalten
                    }
                } else {
                    System.out.println("Ungültige Eingabe. Bitte geben Sie eine Zahl zwischen 1 und 4 ein.");
                    myObj.next(); // Konsumiert ungültige Eingabe
                    continue; // Schleife neu starten, um eine gültige Eingabe zu erhalten
                }

                // Benutzereingaben für die zwei Zahlen
                System.out.print("Geben Sie die erste Zahl ein: ");
                num1 = myObj.nextDouble();

                System.out.print("Geben Sie die zweite Zahl ein: ");
                num2 = myObj.nextDouble();

                double result;

                // Auswahl der Rechenoperation basierend auf der Benutzereingabe
                switch (userOptionMenu) {
                    case 1: // Addition
                        result = num1 + num2;
                        System.out.println("Das Ergebnis der Addition ist: " + result);
                        break;

                    case 2: // Subtraktion
                        result = num1 - num2;
                        System.out.println("Das Ergebnis der Subtraktion ist: " + result);
                        break;

                    case 3: // Multiplikation
                        result = num1 * num2;
                        System.out.println("Das Ergebnis der Multiplikation ist: " + result);
                        break;

                    case 4: // Division
                        if (num2 == 0) {
                            System.out.println("Fehler: Division durch 0 ist nicht erlaubt.");
                        } else {
                            result = num1 / num2;
                            System.out.println("Das Ergebnis der Division ist: " + result);
                        }
                        break;

                    default:
                        System.out.println("Ungültige Auswahl.");
                }

                // Beende die Schleife nach einer erfolgreichen Berechnung
                break;

            } catch (InputMismatchException e) {
                // Fehlerbehandlung für ungültige Eingaben
                System.out.println("Ungültige Eingabe. Bitte geben Sie eine gültige Zahl ein.");
                myObj.next(); // Konsumiert ungültige Eingabe
            }
        }

        // Schließt den Scanner und gibt die Ressourcen frei
        myObj.close();
    }
}

/*
 *         ### Erklärung für die Dokumentation
 *
 *      **1. Scanner-Objekt erstellen:**
 *              `Scanner myObj = new Scanner(System.in);`
 *      Erzeugt ein Scanner-Objekt `myObj`, das zur Eingabe von Daten durch den Benutzer verwendet wird.
 *
 *
 *      **2. Initialisierung von Variablen:**
 *              `int userOptionMenu = 0; `
 *              `double num1 = 0, num2 = 0; `
 *      initialisiert Variablen für die Benutzerauswahl und die beiden Zahlen mit Standardwerten.
 *
 *      Vermeidung von Compiler-Warnungen:
 *
 *      Auch wenn die IDE oder der Compiler möglicherweise keine Warnungen anzeigt,
 *      wenn die Variablen in der Schleife korrekt initialisiert werden, ist es eine bewährte Praxis,
 *      sie dennoch bei der Deklaration zu initialisieren, um mögliche Warnungen zu vermeiden und um die Klarheit des Codes zu verbessern.
 *
 *
 *      **3. Endlosschleife:**
 *              `while (true)`
 *       Eine Schleife, die so lange läuft, bis der Benutzer eine gültige Eingabe macht und eine Berechnung durchgeführt wird.
 *
 *
 *      **4. Menü anzeigen:**
 *              `System.out.println(...);`
 *      Zeigt dem Benutzer das Menü mit den verfügbaren Rechenoperationen an.
 *
 *
 *       **5. Benutzereingabe für die Auswahl:**
 *              `if (myObj.hasNextInt()) { ... }`
 *      Prüft, ob die nächste Eingabe eine ganze Zahl ist. Falls ja, wird die Auswahl gespeichert und überprüft, ob sie zwischen 1 und 4 liegt.
 *      Andernfalls wird eine Fehlermeldung ausgegeben.
 *
 *
 *      **6. Eingabe der Zahlen:**
 *              `num1 = myObj.nextDouble();`
 *              `num2 = myObj.nextDouble();`
 *      Fragt den Benutzer nach zwei Zahlen für die Berechnung.
 *
 *
 *      **7. Rechenoperation durchführen:**
 *              `switch (userOptionMenu) { ... }`
 *      Führt die gewünschte Rechenoperation basierend auf der Benutzerauswahl durch und gibt das Ergebnis aus.
 *
 *
 *      **8. Division durch Null überprüfen:**
 *              `if (num2 == 0) { ... }`
 *              Stellt sicher, dass bei einer Division durch Null eine Fehlermeldung ausgegeben wird, um einen Laufzeitfehler zu vermeiden.
 *
 *
 *      **9. Fehlerbehandlung für ungültige Eingaben:**
 *              `catch (InputMismatchException e) { ... }`
 *      Fängt Fehler ab, wenn der Benutzer ungültige Eingaben wie Buchstaben statt Zahlen macht, und gibt eine entsprechende Fehlermeldung aus.
 *
 *
 *      **10. Scanner schließen:**
 *              `myObj.close();`
 *      Schließt den Scanner, um die verwendeten Ressourcen freizugeben.
 *
 *
 *      ### Zusammenfassung
 *
 *      Dieses Programm erstellt einen einfachen Taschenrechner,
 *      der die Grundrechenarten Addition, Subtraktion, Multiplikation und Division unterstützt.
 *
 *      Es enthält auch grundlegende Fehlerbehandlungen, um ungültige Eingaben zu verarbeiten und sicherzustellen,
 *      dass die Division durch Null korrekt behandelt wird.
 */



