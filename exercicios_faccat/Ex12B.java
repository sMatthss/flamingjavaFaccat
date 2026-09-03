package exercicios_faccat;
import java.util.Scanner;

public class Ex12B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double celcius, fahrenheit;

        System.out.println("---Sistema para converter graus Celcius em Fahrenheit ---");
        System.out.print("Digite a temperatura em Celcius: ");
        celcius = sc.nextDouble();

        fahrenheit = (celcius * 9/5) + 32;

        System.out.println("A temperatura em Fahrenheit é: "+fahrenheit+"º");

        sc.close();
    }
}
