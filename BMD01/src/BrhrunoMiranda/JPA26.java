package BrhrunoMiranda;

import java.util.Scanner;

public class JPA26 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 26 - Número primo com while *");
        System.out.println("************************************");

        System.out.print("Digite um número: ");
        int numero = entrada.nextInt();

        int i = 2; 
        boolean primo = true;

        if (numero <= 1) {
            primo = false; 
        } else {
            while (i <= numero / 2) { // 
                if (numero % i == 0) {
                    primo = false;
                    break; 
                }
                i++;
            }
        }

        if (primo) {
            System.out.println("\n O número " + numero + " é primo!");
        } else {
            System.out.println("\n O número " + numero + " não é primo!");
        }


	}

}
