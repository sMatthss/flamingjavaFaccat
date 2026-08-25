package logica_java;
import java.util.Scanner;

public class Subtracao {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int a, b, subtracao;
        System.out.println("Calcular Subtração");
        System.out.print("Digite o primeiro valor: ");
        a = sc.nextInt();

        System.out.print("Digite o segundo valor: ");
        b = sc.nextInt();

        subtracao = a - b;

        System.out.println("Valor: " + subtracao);

        sc.close();
    }
}