package BrhrunoMiranda;

import java.util.Scanner;

public class JPA12 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 12 - Tabuada de um número *");
        System.out.println("************************************");

        System.out.print("Digite um número para ver sua tabuada: ");
        int numero = entrada.nextInt();

        System.out.println("\nTabuada do " + numero + ":");

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

	}

}
