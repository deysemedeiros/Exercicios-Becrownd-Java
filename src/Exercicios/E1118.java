package Exercicios;

import java.util.Scanner;

public class E1118 {

	public static void main(String[] args) {
		
		        Scanner entrada = new Scanner(System.in);

		        int continuar = 1;

		        while (continuar == 1) {
		            double nota1 = -1;
		            double nota2 = -1;

		            // Lê a primeira nota válida
		            while (nota1 < 0 || nota1 > 10) {
		                nota1 = entrada.nextDouble();
		                if (nota1 < 0 || nota1 > 10) {
		                    System.out.println("nota invalida");
		                }
		            }

		            // Lê a segunda nota válida
		            while (nota2 < 0 || nota2 > 10) {
		                nota2 = entrada.nextDouble();
		                if (nota2 < 0 || nota2 > 10) {
		                    System.out.println("nota invalida");
		                }
		            }

		            double media = (nota1 + nota2) / 2.0;
		            System.out.printf("media = %.2f%n", media);

		            // Solicita novo cálculo
		            System.out.println("novo calculo (1-sim 2-nao)");
		            continuar = entrada.nextInt();

		            while (continuar != 1 && continuar != 2) {
		                System.out.println("novo calculo (1-sim 2-nao)");
		                continuar = entrada.nextInt();
		            }
		        }

		        entrada.close();

	}

}
