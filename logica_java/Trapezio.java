package logica_java;
import java.util.Scanner;

public class Trapezio {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float baseMaior, baseMenor, altura, area;

        System.out.println("Descobrir a area de um Trapezio");
        System.out.print("Digite o valor da base maior do trapezio: ");
        baseMaior = sc.nextFloat();

        System.out.print("Digite o valor da base menor do trapezio: ");
        baseMenor = sc.nextFloat();

        System.out.print("Digite a altura de um trapezio: ");
        altura = sc.nextFloat();

        area = (baseMaior + baseMenor) * altura / 2;

        System.out.println("A area do trapezio é: "+area+"cm²");

        sc.close();
    }
}
