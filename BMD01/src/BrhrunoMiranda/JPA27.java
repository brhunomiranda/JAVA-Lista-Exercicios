package BrhrunoMiranda;

import java.util.Scanner;

public class JPA27 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 27 - Quantidade de números ímpares *");
        System.out.println("************************************");

        int contador = 1; 
        int impares = 0; 

        System.out.println("\nDigite 10 números:\n");

        while (contador <= 10) {
            System.out.print("Número " + contador + ": ");
            int numero = entrada.nextInt();

            if (numero % 2 != 0) { 
                impares++;
            }

            contador++;
        }

        System.out.println("\nQuantidade de números ímpares digitados: " + impares);

	}

}
