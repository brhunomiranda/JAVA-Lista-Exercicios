package BrhrunoMiranda;

import java.util.Scanner;

public class JPA07 {

	public static void main(String[] args) {

Scanner entrada = new Scanner(System.in);

		
		System.out.println("**********************************************");
        System.out.println("******* Aluno: Brhuno Miranda - RA 0024829****");
        System.out.println("******Classe JPA 07 - Triângulo válido********");
        System.out.println("**********************************************");
        
        System.out.print("Digite o primeiro lado: ");
        double lado1 = entrada.nextDouble();

        System.out.print("Digite o segundo lado: ");
        double lado2 = entrada.nextDouble();

        System.out.print("Digite o terceiro lado: ");
        double lado3 = entrada.nextDouble();

        // Verifica se os lados formam um triângulo
        if (lado1 < lado2 + lado3 && lado2 < lado1 + lado3 && lado3 < lado1 + lado2) {
            System.out.println("Os lados formam um triângulo!");

            // Verifica o tipo do triângulo
            if (lado1 == lado2 && lado2 == lado3) {
                System.out.println("Tipo: Triângulo equilátero (todos os lados iguais).");
            } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
                System.out.println("Tipo: Triângulo isósceles (dois lados iguais).");
            } else {
                System.out.println("Tipo: Triângulo escaleno (todos os lados diferentes).");
            }
        } else {
            System.out.println("Os lados NÃO formam um triângulo.");
        }

	}

}
