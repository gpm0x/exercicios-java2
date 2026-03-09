package listaexercicio;
import java.util.Scanner;
public class exercicio9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Solicita a distância percorrida
        System.out.print("Digite a distância percorrida (em km): ");
        double distancia = scanner.nextDouble();

        // Solicita o tempo gasto
        System.out.print("Digite o tempo gasto (em horas): ");
        double tempo = scanner.nextDouble();

        // Calcula a velocidade média
        double velocidadeMedia = distancia / tempo;

        // Exibe o resultado
        System.out.println("A velocidade média da viagem foi: " + velocidadeMedia + " km/h");

        scanner.close();
    }

}
