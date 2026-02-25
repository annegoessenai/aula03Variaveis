package aula03Variaveis;

import java.util.Scanner;

public class Conversor {

	public static void main(String[] args) {
// variaveis
		double celsius, fahrenheit;
		
// scanner
		Scanner ler = new Scanner(System.in);
		
// calculo
		System.out.println("Coloque os graus em fahrenheit");
		fahrenheit= ler.nextDouble();
		
		celsius = ((fahrenheit - 32) * 5)/9;
		
// resultado
		System.out.println("Temperatura em celsius ficou:" + celsius);
		ler.close();
	}

}
