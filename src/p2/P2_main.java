package p2;

public class P2_main {

    public static void main(String[] args) {
        // Testbeispiel aus der Aufgabe
        System.out.println(shortenToLowerCase("RindfLeischetikETTierung", 13));
        // Erwartete Ausgabe: "rindfleisch"
    }

    public static String shortenToLowerCase(String input, int shortenBy) {
        // Wenn shortenBy >= Länge des Strings, leeren String zurückgeben
        if (shortenBy >= input.length()) {
            return "";
        }

        // String kürzen: die letzten shortenBy Zeichen entfernen
        String shortened = input.substring(0, input.length() - shortenBy);

        // Ergebnis vollständig in Kleinbuchstaben zurückgeben
        return shortened.toLowerCase();
    }
}