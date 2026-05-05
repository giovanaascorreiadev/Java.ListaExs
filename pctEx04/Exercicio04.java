package pctEx04;

public class Exercicio04 {

	public static void main(String[] args) {
		
	int contador = 0;
	int[] numeros = { 10, 15, 20, 25, 30, 35, 40, 45 };
	
	 for (int i = 0; i < 8; i++) {
	 if (numeros[i] % 2 == 0) {
			contador++;
		}
	}

	System.out.println("A quantidade de números pares é: " + contador);

	
	}
}
