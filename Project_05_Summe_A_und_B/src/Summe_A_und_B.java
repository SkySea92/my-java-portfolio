import java.util.Scanner;

// Definiert die Hauptklasse des Programms
public class Summe_A_und_B {
    // Die main-Methode ist der Einstiegspunkt des Programms
    public static void main(String[] args) {
        // Erstellt ein Scanner-Objekt zur Verarbeitung von Benutzereingaben
        Scanner scanner = new Scanner(System.in);

        // Gibt eine Begrüßung und Erklärung des Programms aus
        System.out.println("Willkommen zu dem Programm\n" +
                "\n! Summe A + B !\n" +
                "\nDas Programm dass sie benutzen ermöglicht es Ihnen zwei Zahlen zu summieren.\n" +
                "\nSie werden erst gebeten die erste Zahl einzugeben und im Nachhinein werden Sie gebeten die zweite Zahl einzugeben.\n" +
                "\nDas Ergebnis dieser zwei Zahlen als wird als summe wieder zurückgegeben.\n");

        // Fordert den Benutzer auf, die erste Zahl einzugeben
        System.out.print("Bitte geben Sie ihre 1 Zahl ein:");
        // Liest die erste Zahl ein und speichert sie in variableA
        int variableA = scanner.nextInt();

        // Fordert den Benutzer auf, die zweite Zahl einzugeben
        System.out.print("\nBitte geben Sie ihre 2 Zahl ein:");
        // Liest die zweite Zahl ein und speichert sie in variableB
        int variableB = scanner.nextInt();

        // Schließt den Scanner, um Ressourcen freizugeben
        scanner.close();

        // Berechnet die Summe der beiden eingegebenen Zahlen
        int sum = (variableA + variableB);

        // Gibt das Ergebnis formatiert aus
        System.out.printf("\nDie Summe von %d und %d ist: %d", variableA, variableB, sum);
    }
}

/*
Zusammenfassung des Programms:

1. Programmzweck:
   Das Programm "Summe A + B" ermöglicht es dem Benutzer, zwei ganze Zahlen einzugeben und berechnet deren Summe.

2. Programmablauf:
   a) Das Programm begrüßt den Benutzer und erklärt seine Funktionsweise.
   b) Der Benutzer wird aufgefordert, die erste Zahl einzugeben.
   c) Der Benutzer wird aufgefordert, die zweite Zahl einzugeben.
   d) Das Programm berechnet die Summe der beiden eingegebenen Zahlen.
   e) Das Ergebnis wird dem Benutzer angezeigt.

3. Wichtige Java-Konzepte und Befehle:
   - `import java.util.Scanner;`: Importiert die Scanner-Klasse für Benutzereingaben.
   - `public class`: Definiert die Hauptklasse des Programms.
   - `public static void main(String[] args)`: Die Hauptmethode, die beim Programmstart ausgeführt wird.
   - `Scanner scanner = new Scanner(System.in)`: Erstellt ein Scanner-Objekt zur Verarbeitung von Eingaben.
   - `System.out.println()` und `System.out.print()`: Geben Text auf der Konsole aus.
   - `scanner.nextInt()`: Liest eine ganze Zahl von der Benutzereingabe.
   - `scanner.close()`: Schließt den Scanner und gibt Ressourcen frei.
   - `int sum = (variableA + variableB)`: Berechnet die Summe zweier Zahlen.
   - `System.out.printf()`: Gibt formatierte Zeichenketten aus.

4. Besonderheiten:
   - Das Programm verwendet `printf` für eine formatierte Ausgabe des Ergebnisses.
   - Es enthält eine ausführliche Begrüßung und Erklärung für den Benutzer.
   - Die Variablennamen sind beschreibend gewählt (variableA, variableB, sum).

Diese Zusammenfassung und die Kommentare im Code sollten Ihnen helfen, den Zweck und die Funktionsweise des Programms später leicht nachvollziehen zu können.
 */