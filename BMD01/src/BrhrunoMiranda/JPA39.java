package BrhrunoMiranda;

import java.util.Scanner;

public class JPA39 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 39 - Validar número entre 1 e 5 *");
        System.out.println("************************************");

        int numero;

        do {
            System.out.print("\nDigite um número entre 1 e 5: ");
            numero = entrada.nextInt();

            if (numero < 1 || numero > 5) {
                System.out.println("Número inválido! Tente novamente.");
            }

        } while (numero < 1 || numero > 5);

        System.out.println("Número válido digitado: " + numero);


	}

}
