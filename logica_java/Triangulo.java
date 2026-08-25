package logica_java;
import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        float base, altura, area;

        System.out.println("Descobrir a area de um Triangulo");
        System.out.print("Digite a base do triangulo: ");
        base = sc.nextFloat();
        
        System.out.print("Digite a altura do triangulo: ");
        altura = sc.nextFloat();

        area = (base * altura) / 2;

        System.out.println("A area do triangulo é: "+area+"cm²");

        sc.close();
    }
}
