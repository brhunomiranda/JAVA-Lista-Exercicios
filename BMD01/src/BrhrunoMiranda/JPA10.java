package BrhrunoMiranda;

import java.util.Scanner;

public class JPA10 {

	public static void main(String[] args) {

Scanner entrada = new Scanner(System.in);

		
		System.out.println("**********************************************");
        System.out.println("******* Aluno: Brhuno Miranda - RA 0024829****");
        System.out.println("******Classe JPA 10 -  Ano bissexto***********");
        System.out.println("**********************************************");
        
        System.out.print("Digite um ano: ");
        int ano = entrada.nextInt();

        // Um ano é bissexto se for divisível por 4 e (não for divisível por 100 ou for divisível por 400)
        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println(ano + " é um ano bissexto. ");
        } else {
            System.out.println(ano + " não é um ano bissexto. ");
        }
        
	}

}
