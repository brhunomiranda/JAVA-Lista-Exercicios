package BrhrunoMiranda;

import java.util.Scanner;

public class JPA23 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		 System.out.println("************************************");
	        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
	        System.out.println("* Classe JPA 23 - Senha correta *");
	        System.out.println("************************************");

	        final String SENHA_CORRETA = "1234"; 
	        String senhaDigitada = "";

	        System.out.println("\nDigite a senha correta para acessar:\n");

	        while (!senhaDigitada.equals(SENHA_CORRETA)) {
	            System.out.print("Senha: ");
	            senhaDigitada = entrada.nextLine();

	            if (!senhaDigitada.equals(SENHA_CORRETA)) {
	                System.out.println("Senha incorreta! Tente novamente.\n");
	            }
	        }

	        System.out.println("\n Senha correta! Acesso liberado.");
	}

}
