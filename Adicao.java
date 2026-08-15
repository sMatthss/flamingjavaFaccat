import java.util.Scanner;

public class Adicao {
    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in);
        
        int a, b, adicao;

        System.out.println("Calcular Adição");
        System.out.print("Digite o primeiro valor: ");
        a = scanner.nextInt();

        System.out.print("Digite o segundo valor: ");
        b = scanner.nextInt();

        adicao = a + b;

        System.out.println("Resultado: " + adicao);

    }
}