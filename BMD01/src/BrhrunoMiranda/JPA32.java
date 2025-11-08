package BrhrunoMiranda;

import java.util.Scanner;

public class JPA32 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 32 - Tabuada com do...while *");
        System.out.println("************************************");

        System.out.print("\nDigite um número para ver sua tabuada: ");
        int numero = entrada.nextInt();

        int i = 1;

        System.out.println("\nTabuada do " + numero + ":\n");

        do {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        } while (i <= 10);

        System.out.println("\nFim da tabuada!");

	}

}
