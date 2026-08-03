import java.util.Scanner;

public class StringUtilities {

    /**
     * Diese Methode kehrt die Zeichenkette um, indem sie die StringBuilder-Klasse verwendet.
     * @param option Die Zeichenkette, die umgekehrt werden soll
     * @return Die umgekehrte Zeichenkette
     */
    public static String stringReverse(String option) {
        // Ein StringBuilder-Objekt wird erstellt, das die Zeichenkette enthält
        StringBuilder sb = new StringBuilder(option);
        // Die Methode reverse() des StringBuilders kehrt die Zeichenkette um und gibt sie als String zurück
        return sb.reverse().toString();
    }

    /**
     * Diese Methode kehrt eine Zeichenkette manuell um, indem sie jedes Zeichen von hinten nach vorne liest.
     * @param option Die Zeichenkette, die umgekehrt werden soll
     * @return Die umgekehrte Zeichenkette
     */
    public static String stringReverse_2(String option) {
        // Ein leeres String-Objekt, das die umgekehrte Zeichenkette speichern wird
        String reversed = "";

        // Eine Schleife, die die Zeichenkette von hinten nach vorne durchläuft
        for (int i = option.length() - 1; i >= 0; i--) {
            // Zeichen werden einzeln zum reversed-String hinzugefügt
            reversed += option.charAt(i);
        }

        // Die umgekehrte Zeichenkette wird zurückgegeben
        return reversed;
    }

    public static void main(String[] args) {
        // Ein Scanner-Objekt wird erstellt, um Benutzereingaben zu lesen
        Scanner myScanner = new Scanner(System.in);

        // Einführungstext wird ausgegeben
        System.out.println("Willkommen zu dem Programm: !!!Zeichenkette umkehren!!!"
                + "\n" +
                "Im folgenden Beispiel werden wir sie Bitten 2 Zeichenkette einzugeben."
                + "\n");

        // Der Benutzer wird aufgefordert, die erste Zeichenkette einzugeben
        System.out.print("Bitte geben sie ihre 1. Zeichenkette ein: ");
        String userInput = myScanner.nextLine(); // Die Benutzereingabe wird als String gespeichert

        // Der Benutzer wird aufgefordert, die zweite Zeichenkette einzugeben
        System.out.print("\nBitte geben sie ihre 2. Zeichenkette ein: ");
        String userInput2 = myScanner.nextLine(); // Die zweite Benutzereingabe wird als String gespeichert

        // Die erste umgekehrte Zeichenkette wird mit der ersten Methode ausgegeben
        System.out.println("\n1. Eingegebene Zeichenkette sieht Umgekehrt so aus: " + stringReverse(userInput));

        // Die zweite umgekehrte Zeichenkette wird mit der zweiten Methode ausgegeben
        System.out.println("2. Eingegebene Zeichenkette sieht Umgekehrt so aus: " + stringReverse_2(userInput2));

        // Der Scanner wird geschlossen, um Ressourcen freizugeben
        myScanner.close();
    }
}

/*
```
        ### Dokumentation

#### Einführung:
Dieses Java-Programm zeigt zwei Methoden, um eine Zeichenkette umzukehren:

        1. **Methode 1 (StringBuilder):** Diese Methode verwendet die eingebaute Klasse `StringBuilder`,
         um eine Zeichenkette umzukehren. Sie nutzt die Methode `reverse()`, die speziell für solche Operationen in Java vorgesehen ist.

        2. **Methode 2 (Manuell):** Diese Methode kehrt die Zeichenkette manuell um,
         indem sie von der letzten Position zum Anfang iteriert und jedes Zeichen in eine neue Zeichenkette einfügt.

------------------------------------------------------------------------------------------------------------
#### Erläuterung der Methoden:

        1. **stringReverse(String option):**
        - Verwendet die Klasse `StringBuilder`, um eine Zeichenkette umzukehren.
         Der `StringBuilder` ist ein effizienter Mechanismus, um String-Operationen durchzuführen,
          weil er im Gegensatz zu normalen `String`-Objekten veränderlich ist.

   - `StringBuilder.reverse()` kehrt die Zeichenkette um und gibt diese umgekehrt als String zurück.

2. **stringReverse_2(String option):**
        - Diese Methode durchläuft die Zeichenkette in umgekehrter Reihenfolge mit einer Schleife.

       - In jedem Schritt wird das aktuelle Zeichen zum Anfang einer neuen Zeichenkette hinzugefügt,
        wodurch nach und nach eine umgekehrte Zeichenkette entsteht.

        - Diese Methode ist einfacher zu verstehen, jedoch weniger effizient als die erste Methode,
         da Zeichenketten in Java unveränderlich sind und eine neue Zeichenkette bei jeder Iteration erstellt wird.

---------------------------------------------------------------------------------------------------------
        #### Hauptteil des Programms:

        - Das Programm startet mit dem `main`-Abschnitt, in dem der Benutzer zwei Zeichenketten eingibt.

        - Zuerst wird der Benutzer aufgefordert, eine erste Zeichenkette einzugeben, die mit der Methode `stringReverse()` umgekehrt wird.

        - Danach wird der Benutzer gebeten, eine zweite Zeichenkette einzugeben, die mit der Methode `stringReverse_2()` umgekehrt wird.

        - Am Ende gibt das Programm die umgekehrten Zeichenketten für beide Methoden aus und schließt den Scanner, um Ressourcen freizugeben.

------------------------------------------------------------------------------------------------------------
        #### Verwendung:

        - Dies ist ein Beispielprogramm zur Demonstration von String-Manipulation in Java.

        - Die erste Methode eignet sich für die schnelle Umkehr von Zeichenketten in realen Anwendungen, da sie die Vorteile der `StringBuilder`-Klasse nutzt.

        - Die zweite Methode zeigt, wie man das Problem manuell lösen kann, was lehrreich ist, aber für große Zeichenketten ineffizient sein kann.

----------------------------------------------------------------------------------------------------------------------------

        #### Verbesserungen:

        - Um die Effizienz der zweiten Methode zu verbessern, könnte man stattdessen einen `StringBuilder` oder ein `char[]` verwenden,
            um die Zeichen zu speichern.

        - Falls gewünscht, könnte man eine Eingabeüberprüfung hinzufügen, um sicherzustellen,
         dass der Benutzer gültige Zeichenketten eingibt (zum Beispiel keine leeren Eingaben).


        Das Programm bietet eine gute Basis, um String-Manipulation in Java zu verstehen und zu erweitern!
 */
