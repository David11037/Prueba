package es.upm.prueba;
import java.util.Scanner;

public class Prueba {

	// 12/09/2025 Repaso Programación

	public static void main(String[] arg) {
		int umbral = 5;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Por favor escriba un entero: ");
		
		int x = sc.nextInt();
		
		if(x > umbral) {
			System.out.println("Por encima del umbral");
			int decremento = 0;
			while(x > umbral) {
				decremento--;
				x--;
			}
			System.out.println("Se reduce en " + decremento);
		}
		else if (x == umbral) {
			System.out.println("Exactamente el umbral");
		}
		else {
			System.out.println("Por debajo del umbral");
			//Sumarle 1 tantas veces como sea necesario para llegar al umbral
			int incremento = 0;
			for(int i = x; i < umbral; i++) {
				incremento++;
				x++;
			}
			System.out.println("Se incrementa en " + incremento);
		}
	}
}
