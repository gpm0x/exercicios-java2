package listaexercicio;

import java.util.Scanner;

public class exercicio3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Informe o valor do RAIO");
        double raio = scanner.nextDouble();
        double pi = 3.14;
        double area = pi * (raio * raio);     

        // Resultados
        System.out.print("\n Area do circulo é: " + area);
    }
}
