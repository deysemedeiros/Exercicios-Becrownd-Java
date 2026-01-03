package Exercicios;

import java.util.Scanner;

public class E1114 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
        int senha;

        while (true) {
            senha = entrada.nextInt();

            if (senha == 2002) {
                System.out.println("Acesso Permitido");
                break;
            } else {
                System.out.println("Senha Invalida");
            }
        }


	}

}
