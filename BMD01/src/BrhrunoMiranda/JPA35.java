package BrhrunoMiranda;

import java.util.Scanner;

public class JPA35 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 35 - Número positivo obrigatório *");
        System.out.println("************************************");

        int numero;

        do {
            System.out.print("\nDigite um número positivo: ");
            numero = entrada.nextInt();

            if (numero <= 0) {
                System.out.println("Número inválido! Tente novamente.");
            }

        } while (numero <= 0);

        System.out.println("Número válido digitado: " + numero);


	}

}
