package h2;

public class Node {

    private int value;   // gespeicherter Wert
    private Node next;   // zeigt auf den nächsten Knoten

    public Node(int value) {
        this.value = value;
        this.next = null;   // am Anfang kein Nachfolger
    }

    // Getter für Zugriff aus SimpleList
    public int getValue() {
        return value;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}