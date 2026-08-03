public class Board {
    private char[][] board;

    // Konstruktor, der das 3x3-Spielfeld initialisiert
    public Board() {
        board = new char[3][3]; // Erstelle ein leeres 3x3-Tic-Tac-Toe-Feld
        initializeBoard(); // Fülle das Feld mit leeren Zeichen
    }

    // Methode zur Initialisierung des Spielfelds mit Leerzeichen
    public void initializeBoard() {
        // Gehe durch jede Zeile und Spalte des Feldes
        for(int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' '; // Setze jedes Feld auf ein leeres Zeichen
            }
        }
    }

    // Gibt das aktuelle Spielfeld zurück
    public char[][] getBoard() {
        return board; // Rückgabe des Spielfeld-Arrays
    }

    // Aktualisiere das Spielfeld mit einem Symbol ('X' oder 'O') an der gegebenen Position
    public void updateBoard(int row, int col, char symbol) {
        board[row][col] = symbol; // Setze das Symbol auf die angegebene Zeile und Spalte
    }
}


/*
### 1. **Deklaration der Klasse `Board`**

```java
public class Board {
    private char[][] board;
```

- **`public class Board {`**: Dies definiert eine neue Klasse namens `Board`. Diese Klasse repräsentiert das Spielfeld für dein Tic-Tac-Toe-Spiel.
- **`private char[][] board;`**: Hier wird ein zweidimensionales Array `board` deklariert. Das Array ist privat (`private`),
 was bedeutet, dass es nur innerhalb der `Board`-Klasse direkt zugänglich ist.
  Es speichert die Zeichen (`char`), die auf dem Tic-Tac-Toe-Brett platziert werden, z. B. `'X'`, `'O'`, oder ein Leerzeichen `' '`.

### 2. **Konstruktor der `Board`-Klasse**

```java
public Board() {
    board = new char[3][3];
    initializeBoard();
}
```

- **`public Board() {`**: Dies ist der Konstruktor der `Board`-Klasse.
 Ein Konstruktor ist eine spezielle Methode, die aufgerufen wird, wenn eine neue Instanz dieser Klasse erstellt wird.

- **`board = new char[3][3];`**: Hier wird das `board`-Array tatsächlich erstellt.
 Es wird ein neues zweidimensionales Array mit 3 Zeilen und 3 Spalten initialisiert, um das 3x3-Tic-Tac-Toe-Brett zu repräsentieren.

- **`initializeBoard();`**: Der Konstruktor ruft direkt die Methode `initializeBoard()` auf,
 um das Brett zu initialisieren (d. h. es mit leeren Zeichen `' '` zu füllen).

### 3. **Methode `initializeBoard`**

```java
public void initializeBoard() {
    for(int i = 0; i < 3; i ++) {
        for (int j = 0; j < 3; j++) {
            board[i][j] = ' ';
        }
    }
}
```

- **`public void initializeBoard() {`**: Dies ist eine Methode, die das `board`-Array initialisiert.
 Sie hat keinen Rückgabewert (`void`) und ist öffentlich (`public`), sodass sie auch außerhalb der Klasse aufgerufen werden kann, falls nötig.

- **`for(int i = 0; i < 3; i++) {`**: Eine `for`-Schleife, die durch jede der 3 Zeilen des Arrays iteriert.
 Die Variable `i` steht für den Index der Zeilen (0, 1, 2).

- **`for (int j = 0; j < 3; j++) {`**: Eine verschachtelte `for`-Schleife, die durch jede der 3 Spalten in der aktuellen Zeile iteriert.
 Die Variable `j` steht für den Index der Spalten (0, 1, 2).

- **`board[i][j] = ' ';`**: Innerhalb der inneren Schleife wird das Zeichen an der Position `[i][j]` des `board`-Arrays auf ein Leerzeichen `' '` gesetzt.
 Dies sorgt dafür, dass alle Felder des Spielfelds am Anfang leer sind.



### 4. **Methode  'getBoard': Gibt das aktuelle Spielfeld zurück.

### 5. **Methode `updateBoard`:** Diese Methode wird verwendet, um das Spielfeld nach einem Spielzug zu aktualisieren,
     indem das entsprechende Symbol ('X' oder 'O') an der angegebenen Stelle platziert wird.


### **Zusammenfassung**

- **Konstruktion des Arrays:** Das `board`-Array wird als 3x3-Raster erstellt, das die Spielfeldpositionen speichert.
- **Initialisierung:** Das Brett wird durch die Methode `initializeBoard()` mit Leerzeichen gefüllt, sodass alle Positionen am Anfang leer sind.
- **Verwendung von Schleifen:** Die verschachtelten Schleifen durchlaufen jede Position des Arrays, um sicherzustellen,
 dass alle Felder korrekt initialisiert werden.

### **Warum das alles?**

- **Trennung von Deklaration und Initialisierung:**
 Die Deklaration des Arrays (`private char[][] board;`) und die Initialisierung (`board = new char[3][3];`) sind getrennt, um flexibler zu sein.
  So kann das Array später eventuell dynamisch in der Größe angepasst werden, falls nötig.

- **Initialisierungsmethode:** Das Nutzen einer separaten Methode `initializeBoard()` macht den Code klarer und modularer.
 Falls du später das Board auf andere Weise initialisieren möchtest (z. B. mit bestimmten vorgegebenen Zeichen),
  kannst du einfach die `initializeBoard()`-Methode anpassen, ohne den Konstruktor ändern zu müssen.


  Erläuterung:

    Board Klasse: Diese Klasse repräsentiert das Spielfeld für das Tic-Tac-Toe-Spiel.
     Es handelt sich um ein 3x3-Gitter, das in einem zweidimensionalen Array (char[][]) gespeichert wird.

    Konstruktor: Initialisiert das Spielfeld und füllt es mit leeren Zeichen (' ').

    initializeBoard: Füllt das gesamte Spielfeld mit leeren Zeichen.

    getBoard: Gibt das aktuelle Spielfeld zurück.

    updateBoard: Diese Methode wird verwendet, um das Spielfeld nach einem Spielzug zu aktualisieren,
     indem das entsprechende Symbol ('X' oder 'O') an der angegebenen Stelle platziert wird.


 */