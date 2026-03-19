//Desafio: Utilizando if, else if faça uma verificação se o número é ímpar ou par.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = entrada.nextInt();

        if (numero % 2 == 0) {
            System.out.println("Número Par");
        } else {
            System.out.println("Número Ímpar");
        }
        entrada.close();
    }
}