package pctEx02;

import java.util.Scanner;

public class Exercicio02 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
        int resultado = 0;
		int[] numeros = { 10, 20, 30, 40, 50 };
		for (int i = 0; i < 5; i++) {
			resultado+= numeros[i];
			
		}
		
		System.out.println("O resultado é: " + resultado);

	}

}
