package h2;

public class H2_main {

    public static void main(String[] args) {

        SimpleList myList = new SimpleList();

        // Beispiel aus Aufgabenblatt
        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        System.out.println("Start:       " + myList);

        // insertAfter(45, 4)
        boolean inserted = myList.insertAfter(45, 4);
        System.out.println("insertAfter(45, 4) -> " + inserted);
        System.out.println("Nach insert: " + myList);

        // findFirst(45)
        Node first45 = myList.findFirst(45);
        if (first45 != null) {
            System.out.println("Erstes 45-Element: " + first45.getValue());
        } else {
            System.out.println("Kein 45 gefunden");
        }

        // delete(45)
        boolean deleted = myList.delete(45);
        System.out.println("delete(45) -> " + deleted);
        System.out.println("Nach delete: " + myList);
    }
}