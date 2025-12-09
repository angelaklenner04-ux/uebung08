package p1;

public class P1_main {

	public static void main(String[] args) {
	System.out.println(getNumber(10));  // Ausgabe: 0
	System.out.println(getNumber(100)); // Ausgabe:42

	}

	public static int getNumber(int a) {
		return (a > 42) ? 42 : 0;
	}
	
}
