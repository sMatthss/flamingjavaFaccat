import java.util.Scanner;

public class Divisao {
    
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        float a, b, divisao;

        System.out.println("Calcular Divisão");
        System.out.print("Digite o primeiro valor: ");
        a = scanner.nextFloat();

        System.out.print("Digite o segundo valor: ");
        b = scanner.nextFloat();
        
        divisao = a / b;

        System.out.println("Valor: " + divisao);

    }


}
