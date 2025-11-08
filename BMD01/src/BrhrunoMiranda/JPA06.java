package BrhrunoMiranda;

import java.util.Scanner;

public class JPA06 {

	public static void main(String[] args) {

Scanner entrada = new Scanner(System.in);

		
		System.out.println("**********************************************");
        System.out.println("******* Aluno: Brhuno Miranda - RA 0024829****");
        System.out.println("******Classe JPA 06 - Multiplo de 3 e/ou 5****");
        System.out.println("**********************************************");
        
        System.out.print("Digite um número: ");
        int numero = entrada.nextInt();

        boolean multiploDe3 = (numero % 3 == 0);
        boolean multiploDe5 = (numero % 5 == 0);

        if (multiploDe3 && multiploDe5) {
            System.out.println("O número é múltiplo de 3 e de 5.");
        } else if (multiploDe3) {
            System.out.println("O número é múltiplo de 3.");
        } else if (multiploDe5) {
            System.out.println("O número é múltiplo de 5.");
        } else {
            System.out.println("O número não é múltiplo de 3 nem de 5.");
        }
        
	}

}
