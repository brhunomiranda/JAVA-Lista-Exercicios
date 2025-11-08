package BrhrunoMiranda;

import java.util.Scanner;

public class JPA29 {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 29 - Contar dígitos de um número *");
        System.out.println("************************************");

        System.out.print("Digite um número positivo: ");
        int numero = entrada.nextInt();

        int contador = 0;

        if (numero == 0) {
            contador = 1; 
        } else {
            while (numero > 0) {
                numero = numero / 10;
                contador++;
            }
        }

        System.out.println("\nO número digitado tem " + contador + " dígito(s).");


	}

}
