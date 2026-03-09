package listaexercicio;

import java.util.Scanner;

public class exercicio7 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o valor do produto: ");
        double preco = scanner.nextDouble();
        System.out.print("Insira o valor do desconto: ");
        double desconto = scanner.nextDouble();
        double porcentagem = preco * (desconto / 100);

        System.out.print("O valor é: " + porcentagem);
        
        scanner.close();
    }
}
