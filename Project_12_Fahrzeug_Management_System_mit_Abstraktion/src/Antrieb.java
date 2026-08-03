// Interface Antrieb, das den Antriebsmechanismus für Fahrzeuge definiert
public interface Antrieb {

    // Default-Methode, die eine Standard-Implementierung für die Antriebsart bereitstellt
    default String getAntriebsart() {
        return "Unbekannt"; // Standardmäßig wird "Unbekannt" zurückgegeben, wenn keine spezifische Antriebsart definiert ist
    }
}