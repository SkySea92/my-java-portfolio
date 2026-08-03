import java.util.Scanner;

public class StringArray { // Definiert die Klasse StringArray
    public static void main(String[] args) { // Hauptmethode, Einstiegspunkt des Programms
        String str; // Deklaration der String-Variable, um die Benutzereingabe zu speichern

        Scanner myScnObj = new Scanner(System.in); // Erstellt ein Scanner-Objekt zur Eingabe von der Konsole

        // Fordert den Benutzer auf, eine Zeichenkette einzugeben
        System.out.println("Bitte geben Sie hier eine Zeichenkette ein.");
        str = myScnObj.nextLine(); // Liest die eingegebene Zeichenkette und speichert sie in str

        // Konvertiert die Zeichenkette in ein Zeichenarray
        char[] ch = str.toCharArray();

        // Ausgabe der umgekehrten Zeichenkette
        System.out.println("Umkehrung dieser Zeichenkette ist: ");
        int j = ch.length; // Speichert die Länge des Zeichenarrays in der Variable j

        // Schleife zur Umkehrung der Zeichenkette
        for (int i = j - 1; i >= 0; i--) { // Beginnt von der letzten Position des Arrays bis zur ersten
            System.out.print(ch[i]); // Gibt das Zeichen an der Position i aus
        }

        myScnObj.close(); // Schließt den Scanner, um Ressourcen freizugeben
    }
}

/*

 zb: " Hallo " -> Zeichenlänge 5
ch.length = Zeichenlänge
 int j = ch.length; /// j = 5

weil index bei 0 beginnt /// int i = j - 1
 i = 4;

System.out.print(ch[i]) -> von 4 bis 0 ausgabe.
*/

/*
* Erklärungen der Kommentare:
*
Import-Anweisung: Sie ermöglicht den Zugriff auf die Scanner-Klasse, die für die Eingabe von Benutzerdaten verwendet wird.
*
Klassen- und Methoden-Deklarationen: Erläutert den Beginn der Klasse und der Hauptmethode.
*
Variablen-Deklaration: Beschreibt, was die String-Variable speichert.
*
Scanner-Erstellung: Weist darauf hin, dass ein Objekt zur Eingabe von der Konsole erstellt wird.
*
Benutzereingabe: Erklärt die Aufforderung zur Eingabe und das Einlesen der Zeichenkette.
*
Array-Konvertierung: Beschreibt die Umwandlung des Strings in ein Zeichenarray.
*
Umkehrung und Ausgabe: Erläutert die Schleife, die durch das Array iteriert und die Zeichen in umgekehrter Reihenfolge ausgibt.
*
Scanner schließen: Hinweis, dass der Scanner geschlossen wird, um Ressourcen freizugeben.
*
* */

