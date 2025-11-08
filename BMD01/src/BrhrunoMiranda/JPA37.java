package BrhrunoMiranda;

import java.util.Scanner;

public class JPA37 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 37 - Soma até múltiplo de 10 *");
        System.out.println("************************************");

        int numero;
        int soma = 0;

        do {
            System.out.print("\nDigite um número: ");
            numero = entrada.nextInt();


        } while (numero % 10 != 0); 
        System.out.println("\nNúmero múltiplo de 10 digitado!");
        System.out.println("Soma total dos números digitados: " + soma);


	}

}
