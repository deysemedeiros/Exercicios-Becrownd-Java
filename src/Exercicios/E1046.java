package Exercicios;

import java.util.Scanner;

public class E1046 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

        int inicio = entrada.nextInt();
        int fim = entrada.nextInt();

        int duracao;

        if (inicio < fim) {
            duracao = fim - inicio;
        } else {
            duracao = 24 - inicio + fim;
        }

        System.out.println("O JOGO DUROU " + duracao + " HORA(S)");


	}

}
