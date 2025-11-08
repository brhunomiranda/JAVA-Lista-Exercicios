package BrhrunoMiranda;

import java.util.Scanner;

public class JPA19 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 19 - Verificar número primo *");
        System.out.println("************************************");

        System.out.print("Digite um número: ");
        int numero = entrada.nextInt();

        boolean primo = true; 

        if (numero <= 1) {
            primo = false; 
        } else {
            for (int i = 2; i <= numero / 2; i++) {
                if (numero % i == 0) {
                    primo = false; 
                    break; 
                }
            }
        }

        if (primo) {
            System.out.println(numero + " é um número primo. ");
        } else {
            System.out.println(numero + " não é um número primo. ");
        }

	}

}
