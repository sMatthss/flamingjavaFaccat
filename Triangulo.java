import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        float base, altura, area;

        System.out.println("Descobrir a area de um Triangulo");
        System.out.print("Digite a base do triangulo: ");
        base = scanner.nextFloat();
        
        System.out.print("Digite a altura do triangulo: ");
        altura = scanner.nextFloat();

        area = (base * altura) / 2;

        System.out.println("A area do triangulo é: "+area+"cm²");

    }
}
