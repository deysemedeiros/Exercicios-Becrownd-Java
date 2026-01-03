package Exercicios;

import java.util.Scanner;

public class E1173 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

        // Leitura do valor inteiro
        int V = input.nextInt();

        // Declaração do vetor N com 10 posições
        int[] N = new int[10];

        // Atribui o valor lido à primeira posição
        N[0] = V;

        // Preenche as demais posições com o dobro da anterior
        for (int i = 1; i < 10; i++) {
            N[i] = N[i - 1] * 2;
        }

        // Impressão do vetor conforme o formato solicitado
        for (int i = 0; i < 10; i++) {
            System.out.println("N[" + i + "] = " + N[i]);
        }


	}

}
