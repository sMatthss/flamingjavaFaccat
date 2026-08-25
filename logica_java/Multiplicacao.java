package logica_java;
import java.util.Scanner;

public class Multiplicacao {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int a, b, multiplicacao;

        System.out.println("Calcular Multiplicação");
        System.out.print("Digite o primeiro valor: ");
        a = sc.nextInt();

        System.out.print("Digite o segundo valor: ");
        b = sc.nextInt();

        multiplicacao = a * b;

        System.out.println("Valor: " + multiplicacao);

        sc.close();
    }
}
