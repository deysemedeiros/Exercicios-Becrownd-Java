package Exercicios;

import java.util.Scanner;

public class E1021 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
        double valor = entrada.nextDouble();

        int notas, moedas;
        int centavos = (int) Math.round(valor * 100); // Convertendo para centavos para evitar erro de ponto flutuante

        System.out.println("NOTAS:");

        notas = centavos / 10000;
        System.out.println(notas + " nota(s) de R$ 100.00");
        centavos %= 10000;

        notas = centavos / 5000;
        System.out.println(notas + " nota(s) de R$ 50.00");
        centavos %= 5000;

        notas = centavos / 2000;
        System.out.println(notas + " nota(s) de R$ 20.00");
        centavos %= 2000;

        notas = centavos / 1000;
        System.out.println(notas + " nota(s) de R$ 10.00");
        centavos %= 1000;

        notas = centavos / 500;
        System.out.println(notas + " nota(s) de R$ 5.00");
        centavos %= 500;

        notas = centavos / 200;
        System.out.println(notas + " nota(s) de R$ 2.00");
        centavos %= 200;

        System.out.println("MOEDAS:");

        moedas = centavos / 100;
        System.out.println(moedas + " moeda(s) de R$ 1.00");
        centavos %= 100;

        moedas = centavos / 50;
        System.out.println(moedas + " moeda(s) de R$ 0.50");
        centavos %= 50;

        moedas = centavos / 25;
        System.out.println(moedas + " moeda(s) de R$ 0.25");
        centavos %= 25;

        moedas = centavos / 10;
        System.out.println(moedas + " moeda(s) de R$ 0.10");
        centavos %= 10;

        moedas = centavos / 5;
        System.out.println(moedas + " moeda(s) de R$ 0.05");
        centavos %= 5;

        moedas = centavos / 1;
        System.out.println(moedas + " moeda(s) de R$ 0.01");

	}

}
