package BrhrunoMiranda;

import java.util.Scanner;

public class JPA15 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 15 - Fatorial de um número *");
        System.out.println("************************************");

        System.out.print("Digite um número para calcular o fatorial: ");
        int numero = entrada.nextInt();

        long fatorial = 1;

        for (int i = numero; i >= 1; i--) {
            fatorial *= i; 
        }

        System.out.println("O fatorial de " + numero + " é: " + fatorial);


	}

}
