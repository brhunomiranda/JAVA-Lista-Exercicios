package BrhrunoMiranda;

import java.util.Scanner;

public class JPA24 {

	public static void main(String[] args) {
	   Scanner entrada = new Scanner(System.in);
	   
	   System.out.println("************************************");
       System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
       System.out.println("* Classe JPA 24 - Verificar número positivo *");
       System.out.println("************************************");

       int numero;

       System.out.println("\nDigite números (o programa para quando for positivo):\n");

       while (true) {
           System.out.print("Número: ");
           numero = entrada.nextInt();

           if (numero > 0) {
               System.out.println("\n Você digitou um número positivo!");
               break; 
           } else {
               System.out.println("Número não é positivo. Tente novamente.\n");
           }
       }

       System.out.println("Programa encerrado!");

	}

}
