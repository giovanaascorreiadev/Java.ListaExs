package pctEx03;

public class Exercicio03 {

	public static void main(String[] args) {
	
	int maior= 0; 
	int[] numeros = { 10, 20, 30, 40, 50, 60 };
	for (int i = 0; i < 6; i++) {
	if (numeros[i] > maior) {
    maior = numeros[i];
			}
		}
    
	
	System.out.println("O maior número é: " + maior);



	
	
	}

}
