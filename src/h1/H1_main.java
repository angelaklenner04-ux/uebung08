package h1;

public class H1_main {

    public static void main(String[] args) {
        Bruch b1 = new Bruch(25, 5);
        System.out.println("Vorher: " + b1);
        b1.shorten();
        System.out.println("Nach shorten: " + b1);   // 5/1

        Bruch b2 = new Bruch(15, 9);
        Bruch b3 = new Bruch(5, 3);

        System.out.println("b2: " + b2);             // 15/9
        System.out.println("b3: " + b3);             // 5/3
        System.out.println("Haben b2 und b3 gleichen Wert?");
        System.out.println(b2.hasSameValueAs(b3));   // true
    }
}