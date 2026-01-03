package Exercicios;

import java.util.Scanner;

public class E1047 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

        int horaInicio = entrada.nextInt();
        int minutoInicio = entrada.nextInt();
        int horaFim = entrada.nextInt();
        int minutoFim = entrada.nextInt();

        int totalInicio = horaInicio * 60 + minutoInicio;
        int totalFim = horaFim * 60 + minutoFim;

        int duracaoMinutos;

        if (totalFim > totalInicio) {
            duracaoMinutos = totalFim - totalInicio;
        } else {
            duracaoMinutos = (24 * 60 - totalInicio) + totalFim;
        }

        int duracaoHoras = duracaoMinutos / 60;
        int duracaoRestanteMinutos = duracaoMinutos % 60;

        System.out.printf("O JOGO DUROU %d HORA(S) E %d MINUTO(S)%n", duracaoHoras, duracaoRestanteMinutos);



	}

}
