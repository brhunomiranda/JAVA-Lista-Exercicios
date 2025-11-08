package BrhrunoMiranda;

import java.util.Scanner;

public class JPA05 {

	public static void main(String[] args) {

Scanner entrada = new Scanner(System.in);

		
		System.out.println("**********************************************");
        System.out.println("******* Aluno: Brhuno Miranda - RA 0024829****");
        System.out.println("******Classe JPA 05 - Notas e aprovação*******");
        System.out.println("**********************************************");
        
        System.out.print("Digite a primeira nota: ");
        double nota1 = entrada.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = entrada.nextDouble();

        double media = (nota1 + nota2) / 2;

        System.out.printf("Sua média foi: %.1f%n", media);

        if (media >= 7) {
            System.out.println("Situação: Aprovado ");
        } else if (media >= 5) {
            System.out.println("Situação: Recuperação ");
        } else {
            System.out.println("Situação: Reprovado ");
        }


	}

}
