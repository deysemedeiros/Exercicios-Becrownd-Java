package Exercicios;

import java.util.Scanner;

public class E1020 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner (System.in);
		int idade, anos, meses, dias;

		idade = entrada.nextInt();

		anos = idade / 365;
		idade = idade % 365;

		meses = idade / 30;
		dias = idade % 30;

		System.out.println(anos + " ano(s)");
		System.out.println(meses + " mes(es)");
		System.out.println(dias + " dia(s)");


	}

}
