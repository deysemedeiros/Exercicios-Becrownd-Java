package Exercicios;

import java.util.Scanner;

public class E1017 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner (System.in);
        int tempo, velocidade;
        
        tempo = entrada.nextInt ();
        velocidade = entrada.nextInt ();
        
        double distancia = (velocidade*tempo);
        
        double litros = (distancia / 12.0);
        
        System.out.printf ("%.3f%n", litros);


	}

}
