import java.util.Scanner;

public class TicTacToe {

    Board board = new Board(); // Spielfeldobjekt für das 3x3 Tic-Tac-Toe-Board
    Player player1 = new Player("Spieler 1", 'X'); // Erstellt Spieler 1 mit Namen "Spieler 1" und dem Symbol 'X'
    Player player2 = new Player("Spieler 2", 'O'); // Erstellt Spieler 2 mit Namen "Spieler 2" und dem Symbol 'O'
    Scanner scanner = new Scanner(System.in); // Scanner zur Benutzereingabe

    // Hauptmethode, die das Spiel startet
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe(); // Erstellt ein neues TicTacToe-Objekt
        game.playGame(); // Ruft die Methode auf, um das Spiel zu starten
    }

    // Methode, die den Spielablauf steuert
    public void playGame() {
        boolean gameOver = false; // Flag, um anzuzeigen, ob das Spiel vorbei ist
        Player currentPlayer = player1; // Der Spieler 1 beginnt das Spiel

        // Schleife, die das Spiel so lange wiederholt, bis es beendet ist
        while (!gameOver) {
            displayBoard(); // Zeige das Spielfeld an

            // Der aktuelle Spieler macht seinen Zug
            int[] move = currentPlayer.makeMove(scanner, board.getBoard());
            int row = move[0]; // Zeilenindex aus der Benutzereingabe
            int col = move[1]; // Spaltenindex aus der Benutzereingabe

            // Aktualisiere das Spielfeld mit dem Zug des aktuellen Spielers
            board.updateBoard(row, col, currentPlayer.getSymbol());

            // Überprüfe, ob der aktuelle Spieler gewonnen hat
            if (checkWin(currentPlayer.getSymbol())) {
                displayBoard(); // Zeige das aktuelle Spielfeld an
                System.out.println("\n" + currentPlayer.getName() + " hat gewonnen!"); // Gib den Gewinner aus
                gameOver = true; // Setze das Spielende-Flag auf true
            } else if (isBoardFull()) {
                displayBoard(); // Zeige das Spielfeld an
                System.out.println("\nDas Spiel endet Unentschieden!\n"); // Gib aus, dass es ein Unentschieden gibt
                gameOver = true; // Setze das Spielende-Flag auf true
            }

            // Wechsel den Spieler nach jedem Zug
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }
    }

    // Methode zur Anzeige des aktuellen Spielfelds
    public void displayBoard() {
        char[][] boardArray = board.getBoard(); // Hol das 3x3-Spielfeld als 2D-Array
        // Gehe durch jede Zeile und Spalte und drucke den aktuellen Zustand des Spielfelds
        for (int i = 0; i < boardArray.length; i++) {
            for (int j = 0; j < boardArray[i].length; j++) {
                System.out.print(boardArray[i][j] + " "); // Zeige das Symbol im Spielfeld
            }
            System.out.println(); // Zeilenumbruch nach jeder Zeile
        }
    }

    // Methode, die überprüft, ob der aktuelle Spieler gewonnen hat
    public boolean checkWin(char symbol) {
        // Überprüfe die Zeilen und Spalten
        for (int i = 0; i < 3; i++) {
            if (board.getBoard()[i][0] == symbol &&
                    board.getBoard()[i][1] == symbol &&
                    board.getBoard()[i][2] == symbol) {
                return true; // Der Spieler hat in einer Zeile gewonnen
            }
            if (board.getBoard()[0][i] == symbol &&
                    board.getBoard()[1][i] == symbol &&
                    board.getBoard()[2][i] == symbol) {
                return true; // Der Spieler hat in einer Spalte gewonnen
            }
        }
        // Überprüfe die Diagonalen
        if (board.getBoard()[0][0] == symbol &&
            board.getBoard()[1][1] == symbol &&
            board.getBoard()[2][2] == symbol) {
            return true; // Der Spieler hat auf der Hauptdiagonale gewonnen
        }
        if (board.getBoard()[0][2] == symbol &&
            board.getBoard()[1][1] == symbol &&
            board.getBoard()[2][0] == symbol) {
            return true; // Der Spieler hat auf der anderen Diagonale gewonnen
        }
        return false; // Kein Gewinn
    }

    // Methode zur Überprüfung, ob das Spielfeld voll ist
    public boolean isBoardFull() {
        char[][] boardArray = board.getBoard(); // Hol das Spielfeld als 2D-Array
        // Überprüfe jedes Feld des Spielfelds
        for (int i = 0; i < boardArray.length; i++) {
            for (int j = 0; j < boardArray[i].length; j++) {
                if (boardArray[i][j] == ' ') { // Wenn es noch leere Felder gibt
                    return false; // Spielfeld ist nicht voll
                }
            }
        }
        return true; // Spielfeld ist voll
    }
}

/*
```
        ### Dokumentation und Erklärungen der Klasse `TicTacToe`:

        #### 1. **`TicTacToe` Klasse**:
Diese Klasse steuert den gesamten Spielablauf des Tic-Tac-Toe-Spiels. Sie verwaltet das Spielfeld (ein `Board`-Objekt), zwei Spieler (`Player`-Objekte) und die Eingaben des Nutzers (mittels `Scanner`).

        #### 2. **Attribute**:
        - `Board board`: Ein Objekt der `Board`-Klasse, das das Spielfeld darstellt.
        - `Player player1` und `Player player2`: Zwei Spieler-Objekte, die das Spiel spielen. Jeder Spieler hat einen Namen und ein Symbol ('X' oder 'O').
        - `Scanner scanner`: Ein Scanner-Objekt zur Verarbeitung der Eingaben des Spielers.

#### 3. **Methode `playGame`**:
        - Diese Methode startet das Spiel und wiederholt es in einer Schleife, bis entweder ein Spieler gewinnt oder das Spielfeld voll ist.
        - Der aktuelle Spieler wird in jeder Runde gewechselt.
        - Wenn ein Spieler gewinnt oder das Spiel unentschieden endet, wird die Schleife beendet.

        #### 4. **Methode `displayBoard`**:
        - Zeigt das aktuelle Spielfeld in der Konsole an, indem es jede Zeile und Spalte durchläuft und den Inhalt (`X`, `O` oder `' '`) ausgibt.

        #### 5. **Methode `checkWin`**:
        - Überprüft, ob ein Spieler gewonnen hat, indem die Zeilen, Spalten und Diagonalen des Spielfelds nach einer Übereinstimmung mit dem Symbol des aktuellen Spielers durchsucht werden.

        #### 6. **Methode `isBoardFull`**:
        - Überprüft, ob das Spielfeld voll ist. Wenn kein leeres Feld (`' '`) mehr vorhanden ist, gilt das Spielfeld als voll, und das Spiel endet unentschieden.

        ---

Mit dieser Dokumentation und den Kommentaren sollten alle wesentlichen Teile des Codes klar und verständlich sein.
 Du kannst den Code nun entsprechend nutzen oder erweitern.
 */
