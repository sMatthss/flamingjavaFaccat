package logica_java;
import java.util.Scanner;

public class Retangulo {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        
        float base, altura, area;

        System.out.println("Descobrir a area de um Retangulo");
        System.out.print("Digite a base de um retangulo: ");
        base = sc.nextFloat();
        
        System.out.print("Digite a altura de um retangulo: ");
        altura = sc.nextFloat();
        
        area = base * altura;

        System.out.println("A area do retangulo é: " + area +"cm²");

        sc.close();
    }
}
