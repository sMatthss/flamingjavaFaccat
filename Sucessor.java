import java.util.Scanner;

public class Sucessor {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        
        int numero, sucessor;

        System.out.println("Descobrir Sucessor");
        System.out.print("Digite um número: ");
        numero = scanner.nextInt();

        sucessor = numero + 1;

        System.out.println("O sucessor de: " + numero + " é " + sucessor);

    }
}
