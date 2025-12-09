package p3;

public class P3_main {

    public static void main(String[] args) {
        // Beispiel-Vektoren zum Testen
        int[] a = {1, 2, 3};
        int[] b = {2, -1, 0};   // Skalarprodukt: 1*2 + 2*(-1) + 3*0 = 0 → orthogonal
        int[] c = {3, -3, 0};   // Skalarprodukt: 3 - 6 + 0 = -3 → nicht orthogonal

        int[] mult = elementwiseMultiply(a, b);
        System.out.println("elementwiseMultiply(a, b):");
        for (int x : mult) {
            System.out.print(x + " ");
        }
        System.out.println();

        System.out.println("areOrthogonal(a, b): " + areOrthogonal(a, b)); // true
        System.out.println("areOrthogonal(a, c): " + areOrthogonal(a, c)); // false
    }

    // (a) Elementweise Multiplikation zweier Arrays
    public static int[] elementwiseMultiply(int[] arr1, int[] arr2) {
        // Sind die Arrays nicht gleich lang, leeres Array zurückgeben
        if (arr1.length != arr2.length) {
            return new int[0];
        }

        int[] result = new int[arr1.length];

        for (int i = 0; i < arr1.length; i++) {
            result[i] = arr1[i] * arr2[i];
        }

        return result;
    }

    // (b) Prüfen, ob zwei Arrays/„Vektoren“ orthogonal sind
    public static boolean areOrthogonal(int[] arr1, int[] arr2) {
        int[] multiplied = elementwiseMultiply(arr1, arr2);

        int sum = 0;
        for (int i = 0; i < multiplied.length; i++) {
            sum += multiplied[i];   // Skalarprodukt berechnen
        }

        return sum == 0;
    }
}