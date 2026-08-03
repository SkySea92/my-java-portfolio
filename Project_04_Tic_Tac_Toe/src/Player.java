import java.util.InputMismatchException;
import java.util.Scanner;

public class Player {

    // Attribute für den Spielernamen und das Symbol (X oder O)
    private String name;
    private char symbol;

    // Konstruktor zum Initialisieren eines neuen Spielers mit Name und Symbol
    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }


    /**
     * Diese Methode fragt den Spieler, wo er sein Symbol platzieren möchte,
     * und validiert den Zug. Sie gibt die gewählte Zeile und Spalte als int-Array zurück.
     * @param scanner Scanner-Objekt, um Benutzereingaben zu lesen
     * @param board Das aktuelle Tic-Tac-Toe-Spielbrett
     * @return Ein Array mit zwei Elementen: der gewählten Zeile und Spalte
     */
    public int[] makeMove(Scanner scanner, char[][] board) {
        int row = -1, col = -1; // Variablen für Zeile und Spalte, initialisiert auf -1
        boolean validMove = false; // Flag, um zu überprüfen, ob der Zug gültig ist

        // Schleife, bis ein gültiger Zug eingegeben wird
        do {
            try {
                // Spieler wird nach der Zeile gefragt, in die er setzen möchte
                System.out.println(name + ", wo möchtest du dein " + symbol + " platzieren?\n");
                System.out.print("Zeile (1-3): ");
                row = scanner.nextInt() - 1; // Umwandlung der Benutzer-Eingabe (1-3) in einen Array-Index (0-2)

                // Spieler wird nach der Spalte gefragt, in die er setzen möchte
                System.out.print("Spalte (1-3): ");
                col = scanner.nextInt() - 1; // Umwandlung der Benutzer-Eingabe (1-3) in einen Array-Index (0-2)

                // Überprüfen, ob die eingegebene Position innerhalb des gültigen Bereichs (0-2) liegt
                if (row >= 0 && row < 3 && col >= 0 && col < 3) {
                    // Überprüfen, ob das Feld auf dem Brett leer ist (' ')
                    if (board[row][col] == ' ') {
                        // Zug ist gültig
                        validMove = true;
                    } else {
                        // Feld ist bereits besetzt
                        System.out.println("\nDas Feld ist schon belegt. Bitte wähle ein anderes Feld.\n");
                    }
                } else {
                    // Ungültige Eingabe, da Zeile oder Spalte außerhalb des Bereichs liegt
                    System.out.println("\nUngültige Eingabe. Zeile und Spalte müssen zwischen 1 und 3 liegen.\n");
                }
            } catch (InputMismatchException e) {
                // Fehlerbehandlung bei falscher Eingabe (kein Integer eingegeben)
                System.out.println("\nUngültige Eingabe. Bitte geben Sie eine Zahl ein.\n");
                scanner.next(); // Konsumieren der fehlerhaften Eingabe, um einen neuen Versuch zu ermöglichen
            }
        } while (!validMove); // Wiederhole, bis ein gültiger Zug gemacht wurde

        // Rückgabe der gewählten Zeile und Spalte
        // public int[] makeMove(Scanner scanner, char[][] board)
        return new int[] { row, col };
    }

    /**
     * Gibt das Symbol des Spielers zurück (X oder O).Dieses Symbol wurde im Konstruktor übergeben und in dem Attribut symbol gespeichert.
     * @return Das Spieler symbol
     */
    public char getSymbol() {
        return symbol;
    }

    //Sie gibt den Namen des Spielers zurück. Dieser Name wurde im Konstruktor übergeben und in dem Attribut name gespeichert.
    public String getName() {
        return name;
    }
}

/*
### Dokumentation der `Player`-Klasse

Die `Player`-Klasse repräsentiert einen Spieler im Tic-Tac-Toe-Spiel.
 Sie enthält grundlegende Attribute, um den Spieler zu identifizieren und seine Züge auf dem Spielfeld zu machen. Die Klasse hat vier wesentliche Methoden:

        1. **`Player(String name, char symbol)`**: Der Konstruktor der Klasse Player nimmt zwei Parameter entgegen: den Spielernamen und das Symbol (X oder O).

        2. **`makeMove()`**: Diese Methode erfasst und validiert die Eingabe des Spielers, welcher eine Zeile und Spalte auswählt,
         um sein Symbol auf dem Tic-Tac-Toe-Brett zu platzieren.

        3. **`getSymbol()`**: Diese Methode gibt das Symbol des Spielers (X oder O) zurück,
         das für das Platzieren auf dem Spielfeld verwendet wird,
          und als char gespeichert ist.

        4.  **`getName()`**:Was macht die Methode?
         Sie gibt den Namen des Spielers zurück. Dieser Name wurde im Konstruktor übergeben und in dem Attribut name gespeichert.

    Genauere Erklärung der Methoden

   ###Erklärung des Konstruktors public Player(String name, char symbol)
   ---
   public Player(String name, char symbol) {
    this.name = name;
    this.symbol = symbol;
}
---
    Ein Konstruktor ist eine spezielle Methode, die aufgerufen wird, wenn ein neues Objekt einer Klasse erstellt wird.
     Der Konstruktor der Klasse Player nimmt zwei Parameter entgegen: den Spielernamen und das Symbol (X oder O).

        #Was passiert in dieser Methode?

                -Der übergebene Wert für name (z.B. "Spieler 1") wird dem Attribut name zugewiesen.
                 Dies geschieht durch die Zuweisung this.name = name; .
                  Der this-Bezeichner stellt klar, dass es sich um das Attribut des Objekts handelt und nicht um den Parameter der Methode.

                -Ebenso wird der übergebene Wert für symbol (z.B. 'X' oder 'O') dem Attribut symbol des Objekts zugewiesen.

        #Wofür wird der Konstruktor verwendet? Der Konstruktor wird verwendet, um ein neues Player-Objekt zu initialisieren.
                 Sobald ein neues Spieler-Objekt erstellt wird (z.B. Player player1 = new Player("Spieler 1", 'X');),
                  wird dieser Konstruktor aufgerufen, um den Namen und das Symbol des Spielers zu setzen.



        ###Erklärung der Methode public char getSymbol()

 ------------------------------------------------------------------------------------------------------------
        public char getSymbol() {
            return symbol;
        }
 ---------------------------------------------------------------------------------------------------------------------
        Was macht die Methode?
        Diese Methode ist ein Getter für das Attribut symbol des Spielers. Sie gibt das Symbol des Spielers zurück, also entweder 'X' oder 'O'.

        Woher bekommt die Methode das Symbol?
        Das Symbol wird dem Spieler-Objekt beim Erstellen über den Konstruktor zugewiesen, wie in diesem Beispiel:

 -----------------------------------------------------------------------------------------------------------------------
        Player player1 = new Player("Spieler 1", 'X');
 -----------------------------------------------------------------------------------------------------------------------------
        Hier wird das Symbol 'X' dem Spieler player1 zugewiesen, und dieses Symbol wird im Attribut symbol gespeichert.




        ###Erklärung der Methode: public String getName()
              #Diese Methode ist ein Getter für das Attribut name des Spielers.

                -Was macht die Methode? Sie gibt den Namen des Spielers zurück. Dieser Name wurde im Konstruktor übergeben und in dem Attribut name gespeichert.
                -Woher bekommt sie den Namen? Der Name wird dem Spieler-Objekt über den Konstruktor zugewiesen, wenn ein Player-Objekt erstellt wird.

                -An wen gibt die Methode den Namen zurück? Diese Methode wird aufgerufen, wenn eine andere Klasse oder Methode den Namen des Spielers benötigt,
                 z.B. um ihn in einer Ausgabe anzuzeigen (wie in der TicTacToe-Klasse, wo man wissen will, wer gewonnen hat).
                  Wenn die Methode getName() aufgerufen wird, liefert sie den im Attribut name gespeicherten Wert zurück.



                  Zusammenspiel:Wenn du ein neues Player-Objekt erstellst, in der Klasse TicTacToe z.B.:

--------------------------------------------------
Player player1 = new Player("Spieler 1", 'X');
--------------------------------------------------
        wird der Name "Spieler 1" und das Symbol 'X' über den Konstruktor an das Objekt player1 übergeben und gespeichert.

        Später, wenn du die Methode getName() aufrufst, erhältst du den Namen, der bei der Erstellung des Objekts übergeben wurde, z.B.:

------------------------------
System.out.println(player1.getName()); // Ausgabe: Spieler 1
-------------------------------------------------
#############################

             Array: new int[] { row, col };
              Rückgabe ziel: return new int[] { row, col };

                Das zurückgegebene Array int[] { row, col } wird von der aufrufenden Methode in der TicTacToeKlasse verwendet,
                 um zu erfahren, welche Position auf dem Spielbrett der Spieler gewählt hat.

                 Das passiert wenn die makeMove() Methode in der TicTacToeKlasse aufgerufen wird da
                 "return new int[] { row, col };" innerhalb der makeMove() steht
                   Sie wird die Werte row und col verwenden, um den Zug des Spielers auf dem Spielbrett zu platzieren.


 #### Attribute
        - **`name`**: Der Name des Spielers.
        - **`symbol`**: Das Zeichen (X oder O), das der Spieler auf dem Spielfeld platziert.

#### Methoden
- **`Player(String name, char symbol)`**: Konstruktor, der den Spielernamen und das Symbol initialisiert.

        - **`makeMove(Scanner scanner, char[][] board)`**: Methode, um den Spieler zu fragen, wo er sein Zeichen auf dem Brett platzieren möchte.
         Die Methode prüft auch, ob der Zug gültig ist.

        - **`getSymbol()`**: Gibt das Spieler symbol zurück.
        - **`getName()`**: Diese Methode ist ein Getter für das Attribut name des Spielers.



### Kommentar zu `scanner.nextInt() - 1`

Der Ausdruck `scanner.nextInt() - 1` bedeutet Folgendes:

        - **`scanner.nextInt()`** liest eine Ganzzahl (Integer) aus der Benutzereingabe.
        - **`- 1`** passt die Zahl an, um sie von einer Benutzer-eingabe freundlichen Skala (1 bis 3) auf den Array-Index (0 bis 2) zu reduzieren,
         da Arrays in Java bei 0 indiziert sind.

Wenn der Benutzer also eine Zeile 1 wählt, wird dies durch `1 - 1 = 0` in den Array-Index 0 übersetzt, sodass auf das korrekte Feld zugegriffen werden kann.



### Zusammenfassung

Die `Player`-Klasse sorgt dafür, dass der Spieler gültige Züge macht und nur auf leere Felder setzt.

 Der Ausdruck `scanner.nextInt() - 1` ist notwendig, um die Benutzereingaben, die von 1 bis 3 reichen,
  an die Array-Indizes (0 bis 2) anzupassen. Die Methode `makeMove()` läuft in einer Schleife, bis der Spieler einen gültigen Zug gemacht hat.
 */