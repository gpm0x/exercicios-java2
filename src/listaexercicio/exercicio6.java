package listaexercicio;

import java.util.Scanner;

public class exercicio6 {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

        // Solicita o valor em metros
        System.out.print("Digite o valor em metros: ");
        double metros = scanner.nextDouble();

        // Conversões
        double centimetros = metros * 100;     // 1 metro = 100 cm
        double milimetros = metros * 1000;     // 1 metro = 1000 mm
        double quilometros = metros / 1000;    // 1000 metros = 1 km

        // Exibe os resultados
        System.out.println("Valor em centímetros: " + centimetros);
        System.out.println("Valor em milímetros: " + milimetros);
        System.out.println("Valor em quilômetros: " + quilometros);

        scanner.close();
    }

}
