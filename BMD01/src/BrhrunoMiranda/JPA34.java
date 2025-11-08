package BrhrunoMiranda;

import java.util.Scanner;

public class JPA34 {

	public static void main(String[] args) {

		 Scanner entrada = new Scanner(System.in);

	        System.out.println("************************************");
	        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
	        System.out.println("* Classe JPA 34 - Pedir senha até acertar *");
	        System.out.println("************************************");

	        int senha;

	        do {
	            System.out.print("\nDigite a senha: ");
	            senha = entrada.nextInt();

	            if (senha != 1111) {
	                System.out.println("Senha incorreta! Tente novamente.");
	            }

	        } while (senha != 1111);

	        System.out.println("Acesso liberado!");

	}

}
