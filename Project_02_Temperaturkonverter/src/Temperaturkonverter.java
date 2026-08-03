import java.util.InputMismatchException;
import java.util.Scanner;

public class Temperaturkonverter {

    // Methode zur Umrechnung von Celsius in Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // Methode zur Umrechnung von Fahrenheit in Celsius
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {

        // Erstellen eines Scanner-Objekts für die Eingabe von der Konsole
        Scanner myObj = new Scanner(System.in);

        int BenutzerOptionMenu = 0; // Variable zur Speicherung der Benutzeroption
        double TemperaturEingabe = 0; // Variable zur Speicherung der eingegebenen Temperatur

        while (true) { // Unendliche Schleife für die Programmausführung

            try {
                // Anzeigen des Menüs für die Auswahl der Umrechnung
                System.out.println("""
                
                Welche Konvertierung möchten Sie eingeben?
                
                1. Celsius zu Fahrenheit
                2. Fahrenheit zu Celsius
                
                Bitte geben Sie als Option die Zahl (1 oder 2) ein.
                
                """);

                // Überprüfen, ob die nächste Eingabe eine ganze Zahl ist
                if (myObj.hasNextInt()) {
                    BenutzerOptionMenu = myObj.nextInt();

                    // Überprüfen, ob die eingegebene Zahl zwischen 1 und 2 liegt
                    if (BenutzerOptionMenu < 1 || BenutzerOptionMenu > 2) {
                        System.out.println("\nBitte wählen Sie eine gültige Option zwischen 1 und 2.\n");
                        continue; // Zurück zum Anfang der Schleife, wenn die Auswahl ungültig ist
                    }
                } else {
                    // Fehlermeldung bei ungültiger Eingabe
                    System.out.println("Ungültige Eingabe. Bitte geben Sie eine Zahl zwischen 1 und 2 ein.");
                    myObj.next(); // Eingabe zurücksetzen
                    continue; // Zurück zum Anfang der Schleife
                }

                double Ergebnis; // Variable zur Speicherung des Umrechnungsergebnisses

                // Verarbeiten der Benutzeroption
                switch (BenutzerOptionMenu) {
                    case 1:
                        // Anzeige der Option für die Umrechnung von Celsius in Fahrenheit
                        System.out.println("""
                        
                        Sie haben die Option
                        
                        (1. Celsius zu Fahrenheit) ausgewählt.
                        
                        Geben Sie jetzt eine Temperatur ein:
                        
                        """);

                        TemperaturEingabe = myObj.nextDouble(); // Eingabe der Temperatur
                        Ergebnis = celsiusToFahrenheit(TemperaturEingabe); // Aufruf der Methode zur Umrechnung
                        // Ausgabe des Ergebnisses auf der Konsole
                        System.out.println("Das Ergebnis in Fahrenheit lautet: " + String.format("%.1f", Ergebnis));
                        break;

                    case 2:
                        // Anzeige der Option für die Umrechnung von Fahrenheit in Celsius
                        System.out.println("""
                        
                        Sie haben die Option
                        
                        (2. Fahrenheit zu Celsius) ausgewählt.
                        
                        Geben Sie jetzt eine Temperatur ein:
                        
                        """);

                        TemperaturEingabe = myObj.nextDouble(); // Eingabe der Temperatur
                        Ergebnis = fahrenheitToCelsius(TemperaturEingabe); // Aufruf der Methode zur Umrechnung
                        // Ausgabe des Ergebnisses auf der Konsole
                        System.out.println("Das Ergebnis in Celsius lautet: " + String.format("%.1f", Ergebnis));
                        break;

                    default:
                        // Fehlermeldung bei ungültiger Auswahl
                        System.out.println("\nUngültige Auswahl.");
                }

                break; // Beenden der Schleife nach der Berechnung

            } catch (InputMismatchException e) {
                // Fehlermeldung bei Eingabefehlern, wenn keine gültige Zahl eingegeben wird
                System.out.println("\nUngültige Eingabe. Bitte geben Sie eine gültige Zahl ein.");
                myObj.next(); // Eingabe zurücksetzen
            }
        }

        // Abschlussmeldung und Schließen des Scanner-Objekts
        System.out.println("Das Programm wird beendet.");
        myObj.close();
    }
}

/*
### Zusammenfassung der Kommentare:

1. **Methoden zur Temperaturumrechnung**: Erklärt, welche Umrechnungen durchgeführt werden.
2. **Eingabe- und Menüoptionen**: Beschreibt die Eingabe des Benutzers und die Auswahl der Umrechnung.
3. **Fehlerbehandlung**: Klärt, wie Eingabefehler behandelt werden.
4. **Ausgabe der Ergebnisse**: Erklärt, wie die Ergebnisse auf der Konsole angezeigt werden.
5. **Programmbeendigung**: Gibt an, wie das Programm abgeschlossen wird.

Diese Kommentare sollten helfen, den Code besser zu verstehen und wie die verschiedenen Teile des Programms zusammenarbeiten.
 */
