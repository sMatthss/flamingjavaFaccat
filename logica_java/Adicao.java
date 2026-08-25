package logica_java;
import java.util.Scanner;

public class Adicao {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        
        int a, b, adicao;

        System.out.println("Calcular Adição");
        System.out.print("Digite o primeiro valor: ");
        a = sc.nextInt();

        System.out.print("Digite o segundo valor: ");
        b = sc.nextInt();

        adicao = a + b;

        System.out.println("Resultado: " + adicao);
        
        sc.close();
    }
}