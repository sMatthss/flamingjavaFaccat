import java.util.Scanner;

public class Trapezio {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float baseMaior, baseMenor, altura, area;

        System.out.println("Descobrir a area de um Trapezio");
        System.out.print("Digite o valor da base maior do trapezio: ");
        baseMaior = scanner.nextFloat();

        System.out.print("Digite o valor da base menor do trapezio: ");
        baseMenor = scanner.nextFloat();

        System.out.print("Digite a altura de um trapezio: ");
        altura = scanner.nextFloat();

        area = (baseMaior + baseMenor) * altura / 2;

        System.out.println("A area do trapezio é: "+area+"cm²");

    }
}
