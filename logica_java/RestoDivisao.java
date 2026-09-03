package logica_java;
import java.util.Scanner;


public class RestoDivisao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero, restoNumero;

        System.out.println("---Sistema para descobrir o resto da divisão---");
        System.out.print("Digite um numero qualquer: ");
        numero = sc.nextByte();

        restoNumero = numero % 2;

        System.out.println("O resto da divisão de: "+numero+" é "+restoNumero);

        sc.close();
    }
}
