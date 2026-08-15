import java.util.Scanner;

public class Antecessor {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int numero, antecessor;

        System.out.println("Descobrir Antecessor");
        System.out.print("Digite um número: ");
        numero = scanner.nextInt();

        antecessor = numero - 1;

        System.out.println("O antecessor de: " + numero + " é " + antecessor);


    }
}
