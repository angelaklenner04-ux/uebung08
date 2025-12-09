package h2;

public class SimpleList {

    private Node head;   // Kopfknoten

    // Konstruktor: erstellt Kopfknoten mit Dummy-Wert
    public SimpleList() {
        head = new Node(Integer.MIN_VALUE);
        head.setNext(null);    // Liste ist anfangs leer
    }

    // Erstes echtes Element der Liste
    public Node getFirst() {
        return head.getNext(); // kann auch null sein
    }

    // Letztes Element der Liste
    public Node getLast() {
        Node first = getFirst();
        if (first == null) {
            return null;   // Liste leer
        }

        Node current = first;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        return current;
    }

    // Fügt newValue am Ende der Liste an
    public void append(int newValue) {
        Node newNode = new Node(newValue);

        if (getFirst() == null) {
            head.setNext(newNode);
        } else {
            Node last = getLast();
            last.setNext(newNode);
        }
    }

    // Erstes Vorkommen von value finden
    public Node findFirst(int value) {
        Node current = head.getNext();

        while (current != null) {
            if (current.getValue() == value) {
                return current;
            }
            current = current.getNext();
        }
        return null; // nicht gefunden
    }

    // InsertAfter(preValue, newValue)
    public boolean insertAfter(int preValue, int newValue) {
        Node preNode = findFirst(preValue);

        if (preNode == null) {
            return false;   // preValue existiert nicht
        }

        Node newNode = new Node(newValue);
        newNode.setNext(preNode.getNext());
        preNode.setNext(newNode);

        return true; // erfolgreich eingefügt
    }

    // Delete(value) – löscht erstes Vorkommen
    public boolean delete(int value) {

        Node current = head;
        // wir starten beim Kopfknoten, damit wir den Vorgänger kennen

        while (current.getNext() != null) {
            if (current.getNext().getValue() == value) {
                // Knoten entfernen
                current.setNext(current.getNext().getNext());
                return true;
            }
            current = current.getNext();
        }

        return false; // kein Treffer
    }

    // toString – für schöne Ausgabe
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        Node current = head.getNext();
        while (current != null) {
            sb.append(current.getValue());
            if (current.getNext() != null) sb.append(",");
            current = current.getNext();
        }

        return sb.toString();
    }
}