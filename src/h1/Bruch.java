package h1;

public class Bruch {

    // besser gekapselt:
    private int zaehler;
    private int nenner;

    // Konstruktor
    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    // ggT-Methode (größter gemeinsamer Teiler)
    // Aufgabe: private, int, Parameter (int x, int y)
    private int ggT(int x, int y) {
        // Euklidischer Algorithmus
        while (y != 0) {
            int rest = x % y;
            x = y;
            y = rest;
        }
        return x;
    }

    // Bruch mit Hilfe von ggT kürzen
    public void shorten() {
        int g = ggT(zaehler, nenner);
        zaehler = zaehler / g;
        nenner = nenner / g;
    }

    // Prüfen, ob zwei Brüche denselben Wert haben
    public boolean hasSameValueAs(Bruch b) {
        // a/b == c/d  <=>  a*d == b*c
        return this.zaehler * b.nenner == this.nenner * b.zaehler;
    }

    // Nur für schöne Ausgabe in main()
    @Override
    public String toString() {
        return zaehler + "/" + nenner;
    }
}