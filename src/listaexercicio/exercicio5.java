package listaexercicio;

import java.util.Scanner;

public class exercicio5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print(" Informe sua idade: ");
        int idadeAnos = scanner.nextInt();
        // Converte para dias (365 dias por ano)
        int idadeDias = idadeAnos * 365;

        // Exibe o resultado
        System.out.println("Sua idade em dias é: " + idadeDias);

        scanner.close();

    }

}
