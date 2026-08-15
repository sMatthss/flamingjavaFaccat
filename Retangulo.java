import java.util.Scanner;

public class Retangulo {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        
        float base, altura, area;

        System.out.println("Descobrir a area de um Retangulo");
        System.out.print("Digite a base de um retangulo: ");
        base = scanner.nextFloat();
        
        System.out.print("Digite a altura de um retangulo: ");
        altura = scanner.nextFloat();
        
        area = base * altura;

        System.out.println("A area do retangulo é: " + area +"cm²");

    }
}
