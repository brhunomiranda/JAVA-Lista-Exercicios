package BrhrunoMiranda;

import java.util.Scanner;

public class JPA22 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 22 - Soma até digitar zero *");
        System.out.println("************************************");

        int numero, soma = 0;

        System.out.println("\nDigite números para somar (0 para encerrar):\n");

        while (true) {
            System.out.print("Número: ");
            numero = entrada.nextInt();

            if (numero == 0) {
                break; 
            }

            soma += numero; 
        }

        System.out.println("\nA soma total dos números digitados é: " + soma);
        System.out.println("Programa encerrado!");
	}

}
