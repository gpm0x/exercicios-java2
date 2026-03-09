package listaexercicio;

import java.util.Scanner;

public class exercicio8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita o salário atual
        System.out.print("Digite o salário atual: ");
        double salarioAtual = scanner.nextDouble();

        // Calcula o valor do aumento (15%)
        double aumento = salarioAtual * 0.15;

        // Calcula o novo salário
        double novoSalario = salarioAtual + aumento;

        // Exibe os resultados
        System.out.println("Valor do aumento: R$ " + aumento);
        System.out.println("Novo salário: R$ " + novoSalario);

        scanner.close();
    }
}
