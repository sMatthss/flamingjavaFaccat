package logica_java;
import java.util.Scanner;

public class Circulo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double r, pi, area;

        pi = 3.14;

        System.out.println("Descobrir a area de um Circulo");
        System.out.print("Digite o raio de um circulo: ");
        r = sc.nextDouble();

        area = pi * (r * r);

        System.out.println("A area do circulo é: "+area+"cm²");

        sc.close();
    }
}
