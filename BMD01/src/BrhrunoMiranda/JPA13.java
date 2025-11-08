package BrhrunoMiranda;

public class JPA13 {

	public static void main(String[] args) {

		System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 13 - Soma dos 100 primeiros números *");
        System.out.println("************************************");

        int soma = 0;

        for (int i = 1; i <= 100; i++) {
            soma += i; 
        }

        System.out.println("A soma dos números de 1 a 100 é: " + soma);
		
	}

}
