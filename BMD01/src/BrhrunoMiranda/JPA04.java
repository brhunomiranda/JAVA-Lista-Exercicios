package BrhrunoMiranda;

import java.util.Scanner;

public class JPA04 {

	public static void main(String[] args) {

Scanner entrada = new Scanner(System.in);

		
		System.out.println("**********************************************");
        System.out.println("******* Aluno: Brhuno Miranda - RA 0024829****");
        System.out.println("******Classe JPA 04 - Pode votar?*************");
        System.out.println("**********************************************");
        
        System.out.print("Digite sua idade: ");
        int idade = entrada.nextInt();

        if (idade < 16) {
            System.out.println("Você ainda não pode votar.");
        } else if ((idade >= 16 && idade < 18) || idade > 70) {
            System.out.println("Seu voto é opcional.");
        } else {
            System.out.println("Seu voto é obrigatório.");
        }

	}

}
