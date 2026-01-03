package Exercicios;

import java.util.Scanner;

public class E1013 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner (System.in);
        int a, b, c, maiorAB, maior;
        
        a = entrada.nextInt ();
        b = entrada.nextInt ();
        c = entrada.nextInt ();
        
        maiorAB = (a + b + Math.abs(a - b)) / 2;
        
        maior = (maiorAB + c + Math.abs(maiorAB - c)) / 2;
        
        
        System.out.println(maior + " eh o maior");

	}

}
