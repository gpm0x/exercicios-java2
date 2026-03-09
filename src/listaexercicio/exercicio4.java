package listaexercicio;

import java.util.Scanner;

public class exercicio4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

      
        System.out.print("Informe o valor que você ganha por hora: ");
        double valorHora = scanner.nextDouble();

        System.out.print("Informe as suas horas trabalhadas por dia: ");
        double horasDiarias = scanner.nextDouble();

       
        double horasMensais = horasDiarias * 22;
        double salarioMensal = valorHora * horasMensais;
        double salarioAnual = salarioMensal * 12;

        
        System.out.println("\n--- Resumo Salarial ---");
        System.out.printf("Carga horária mensal: %.1f horas%n", horasMensais);
        System.out.printf("Salário mensal: R$ %.2f%n", salarioMensal);
        System.out.printf("Salário anual (com 12 meses): R$ %.2f%n", salarioAnual);

        scanner.close();
    }
}
