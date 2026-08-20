import java.util.Scanner;

public class Quadrado {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        float a, area;

        System.out.println("Descobrir a area de um Quadrado");
        System.out.print("Digite o tamanho do lado do quadrado: ");
        a = scanner.nextFloat();

        area = a * a;

        System.out.println("A area do quadrado é: "+area+"cm²");

    }
}
