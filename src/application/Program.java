package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Quanto números você vai digitar? ");
		int n = sc.nextInt();
		int [] vect = new int[n];
		int par =0;
		for (int i=0; i<n; i++) {
			System.out.print("Digite um número: ");
			vect[i] = sc.nextInt();
		}
		System.out.println("Números Pares: ");
		for (int i=0; i<n; i++) {
		if (vect[i] %2 == 0 ) { 	
				System.out.println(vect[i]);
				par ++;
		}
		}
		System.out.println("Quantidade de números par: " + par);
		sc.close();
	}

}
