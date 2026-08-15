import java.util.Scanner;

public class Multiplicacao {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int a, b, multiplicacao;

        System.out.println("Calcular Multiplicação");
        System.out.print("Digite o primeiro valor: ");
        a = scanner.nextInt();

        System.out.print("Digite o segundo valor: ");
        b = scanner.nextInt();

        multiplicacao = a * b;

        System.out.println("Valor: " + multiplicacao);


    }
}
