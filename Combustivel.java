package aula03Variaveis;

import java.util.Scanner;

public class Combustivel {

	public static void main(String[] args) {
// variaveis
		double valorLitro, distanciaTotal, consumoMedio, litrosGastos, custoTotal;
		
// scanner		
		Scanner ler = new Scanner(System.in);
	
// dados
		System.out.println("Coloque o valor do litro da gasolina: ");
		valorLitro= ler.nextDouble();
		 
		System.out.println("Coloque a distância total percorrida: ");
		distanciaTotal= ler.nextDouble();
		
		System.out.println("Coloque consumo médio do carro: ");
		consumoMedio= ler.nextDouble();
		
// calculo
		litrosGastos = distanciaTotal / consumoMedio;
        
		custoTotal = litrosGastos * valorLitro;
		
// resultado
		System.out.println("A quantidade de litros gastos:" + litrosGastos);
		ler.close();
		
		System.out.println("O custo total foi:" + custoTotal);
		ler.close();
	}

}
