package listaexercicio;

import java.util.Scanner;

public class exercicio2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Informe a base do Retangulo");
        double baseRet = scanner.nextDouble();
        System.out.print("Informe a altura do Retangulo");
        double alturaRet = scanner.nextDouble();
        double arearetangulo = baseRet * alturaRet;

        System.out.print("Informe a base do Triangulo");
        double baseTri = scanner.nextDouble();
        System.out.print("Informe a altura do Triangulo");
        double alturaTri = scanner.nextDouble();
        double areaTriangulo = (baseTri * alturaTri) / 2;

        // Resultados
        System.out.print("\n Area do Retangulo: " + arearetangulo);
        System.out.print("\n Area do Triangulo: " + areaTriangulo);

        scanner.close();
    }
}
