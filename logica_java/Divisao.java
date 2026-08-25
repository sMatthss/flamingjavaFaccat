package logica_java;
import java.util.Scanner;

public class Divisao {
    
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        float a, b, divisao;

        System.out.println("Calcular Divisão");
        System.out.print("Digite o primeiro valor: ");
        a = sc.nextFloat();

        System.out.print("Digite o segundo valor: ");
        b = sc.nextFloat();
        
        divisao = a / b;

        System.out.println("Valor: " + divisao);

        sc.close();
    }


}
