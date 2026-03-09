package listaexercicio;

import java.util.Scanner;

public class ListaExercicio {

    public static void main(String[] args) {
        String nome;
        int idade;
        double peso, altura, imc;
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Informe o seu nome");
        nome = sc.nextLine();
        System.out.print("Informe o seu idade");
        idade = sc.nextInt();
        System.out.print("Informe o seu peso");
        peso = sc.nextDouble();
        System.out.print("Informe o seu Altura");
        altura = sc.nextDouble();

        imc = peso / Math.pow(altura, 2);
        System.out.printf("Ola %s! Voce tem %d anos e seu IMC e %5.2f", nome, idade, imc);

    }

}
    