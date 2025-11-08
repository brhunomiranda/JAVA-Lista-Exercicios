package BrhrunoMiranda;

import java.util.Scanner;

public class JPA40 {

	public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 40 - Maior número até digitar negativo *");
        System.out.println("************************************");

        int numero;
        int maior = Integer.MIN_VALUE; 

        do {
            System.out.print("\nDigite um número (negativo para encerrar): ");
            numero = entrada.nextInt();

            if (numero >= 0) {
                if (numero > maior) {
                    maior = numero;
                }
            }

        } while (numero >= 0);

        if (maior == Integer.MIN_VALUE) {
            System.out.println("\nNenhum número positivo foi digitado.");
        } else {
            System.out.println("\nO maior número digitado foi: " + maior);
        }

	}

}
