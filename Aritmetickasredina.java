package sredina;

public class Aritmetickasredina {
	int a;
	int b;
	int c;
	Aritmetickasredina(int a, int b, int c) {
		this.a = a;
		this.b = b;
		this.c = c;
	}
	void calculateAS() {
		System.out.println((a + b + c) / 3);
	}
public static void main(String[]args) {
	Aritmetickasredina firstN = new Aritmetickasredina (3, 5, 7);
	Aritmetickasredina secondN = new Aritmetickasredina (13, 25, 29);
	firstN.calculateAS();
	secondN.calculateAS();
}
}
