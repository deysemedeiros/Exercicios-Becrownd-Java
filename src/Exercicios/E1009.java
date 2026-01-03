package Exercicios;

import java.util.Scanner;

public class E1009 {

	public static void main(String[] args) {
		   Scanner entrada = new Scanner (System.in);
	       String NOME;
	       double SALARIOF, VENDAS;
	       
	       NOME = entrada.next ();
	       SALARIOF = entrada.nextDouble ();
	       VENDAS = entrada.nextDouble ();
	       
	       Double TOTAL;
	       TOTAL = (VENDAS*0.15)+(SALARIOF);
	       
	       System.out.printf("TOTAL = R$ %.2f%n", TOTAL);


	}

}
