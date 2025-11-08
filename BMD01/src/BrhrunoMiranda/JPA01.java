package BrhrunoMiranda;

import java.util.Scanner;

public class JPA01 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
	
		System.out.println("**********************************************");
        System.out.println("******* Aluno: Brhuno Miranda - RA 0024829****");
        System.out.println("* Classe JPA 01 - Número positivo ou negativo*");
        System.out.println("**********************************************");
        
        
        System.out.println("Digite um numero: ");
        double numero = entrada.nextDouble();
        
        if(numero > 0) {
        	System.out.println("O numero é positivo.");
        } 
        
        else if (numero < 0) {
            System.out.println("O numero é negativo. ");	
        }
        
        else {
        	System.out.println("O numerp é zero");
        }

	}

}
