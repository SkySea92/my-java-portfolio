import java.util.ArrayList;

// Definition der Klasse Person, die grundlegende Informationen einer Person speichert.
public class Person {

    // Eigenschaften/ Attribute einer Person: Name, Alter und Wohnort.
    String Name;
    int Alter;
    String Wohnort;

    // Konstruktor zur Erstellung eines Person-Objekts mit übergebenen Parametern.
    public Person(String NameErstellen, int AlterErstellen, String WohnortErstellen) {
        this.Name = NameErstellen;       // this.Name bezieht sich auf das Attribut der Klasse und nicht dem Parameter
        this.Alter = AlterErstellen;     // this.Alter bezieht sich auf das Attribut der Klasse und nicht dem Parameter
        this.Wohnort = WohnortErstellen; // this.Wohnort bezieht sich auf das Attribut der Klasse und nicht dem Parameter

    }

    // Standardkonstruktor, der ein Person-Objekt mit Standardwerten erstellt.
    public Person() {
        Name = "Max Mustermann";
        Alter = 22;
        Wohnort = "Unbekannt";
    }

    // Getter-Methoden für den Zugriff auf die privaten Eigenschaften.
    public String getName() {
        return Name;
    }

    public int getAlter() {
        return Alter;
    }

    public String getWohnort() {
        return Wohnort;
    }

    // Setter-Methoden, um die Eigenschaften einer Person zu ändern.
    public void setName(String newName) {
        this.Name = newName;
    }

    public void setAlter(int newAlter) {
        this.Alter = newAlter;
    }

    public void setWohnort(String newWohnort) {
        this.Wohnort = newWohnort;
    }

    // Methode zur Ausgabe aller Informationen der Person.
    public void printPersonInfo() {
        System.out.println("Name: " + Name);
        System.out.println("Alter: " + Alter);
        System.out.println("Wohnort: " + Wohnort);
        System.out.println("");
    }

    // Statische Methode zur Ausgabe der Informationen einer Liste von Personen.
    public static void printAllPersons(ArrayList<Person> personsList) {
        for (Person personArrayVar : personsList) {
            personArrayVar.printPersonInfo();
        }
    }

    public static void main(String[] args) {
        // Erstellen von zwei Person-Objekten mit Standardkonstruktor.
        Person myObjPerson = new Person();
        Person myObjPerson2 = new Person();

        // Setzen von individuellen Werten für das erste Objekt.
        myObjPerson.setName("John");
        myObjPerson.setAlter(33);
        myObjPerson.setWohnort("Lmn str.34");

        // Erste Ausgabe der Informationen von myObjPerson.
        myObjPerson.printPersonInfo();

        // Setzen von individuellen Werten für das zweite Objekt.
        myObjPerson2.setName("Rob");
        myObjPerson2.setAlter(35);
        myObjPerson2.setWohnort("Oli str.56");

        // Erste Ausgabe der Informationen von myObjPerson2.
        myObjPerson2.printPersonInfo();

        // Zweite Ausgabe der Informationen von myObjPerson durch direkte Nutzung der Getter-Methoden.
        System.out.println("Name: " + myObjPerson.getName());
        System.out.println("Alter: " + myObjPerson.getAlter());
        System.out.println("Wohnort: " + myObjPerson.getWohnort());
        System.out.println("");

        // Zweite Ausgabe der Informationen von myObjPerson2 durch direkte Nutzung der Getter-Methoden.
        System.out.println("Name: " + myObjPerson2.getName());
        System.out.println("Alter: " + myObjPerson2.getAlter());
        System.out.println("Wohnort: " + myObjPerson2.getWohnort());
        System.out.println("");

        // Erstellung einer ArrayList zur Speicherung von Person-Objekten.
        ArrayList<Person> personsList = new ArrayList<>();

        // Hinzufügen der beiden Person-Objekte zur Liste.
        personsList.add(myObjPerson);
        personsList.add(myObjPerson2);

        // Ausgabe der Informationen aller Person-Objekte in der Liste mithilfe der printAllPersons-Methode.
        printAllPersons(personsList);

        // Erstellt ein neues Person-Objekt mit dem Standardkonstruktor....für genauere Erklärung siehe Order docs Textdatei → " Warum new Person().."
        Person standardPerson = new Person();

        // Gibt die Informationen der standardPerson mit den Standardwerten aus
        standardPerson.printPersonInfo();
    }
}
