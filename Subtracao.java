import java.util.Scanner;

public class Subtracao {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int a, b, subtracao;
        System.out.println("Calcular Subtração");
        System.out.print("Digite o primeiro valor: ");
        a = scanner.nextInt();

        System.out.print("Digite o segundo valor: ");
        b = scanner.nextInt();

        subtracao = a - b;

        System.out.println("Valor: " + subtracao);


    }
}