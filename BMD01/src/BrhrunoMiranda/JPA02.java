package BrhrunoMiranda;

import java.util.Scanner;

public class JPA02 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		
		System.out.println("**********************************************");
        System.out.println("******* Aluno: Brhuno Miranda - RA 0024829****");
        System.out.println("*******Classe JPA 02 - Número par ou impar****");
        System.out.println("**********************************************");
        
        System.out.println("Digite um numero inteiro: ");
        int numero = entrada.nextInt();
        
        if(numero % 2== 0) {
        	System.out.println("o numero é par.");
        } else {
        	System.out.println("o numero é impar");
        }
	}

}
