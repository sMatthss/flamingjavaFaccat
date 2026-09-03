package exercicios_faccat;
import java.util.Scanner;

public class Ex12A {

    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
        double fahrenheit, celcius; 

        System.out.println("---Sistema para converter graus Fahrenheit em Celcius---");
        System.out.print("Digite a temperatura em Fahrenheit: ");
        fahrenheit = sc.nextDouble();

        celcius = (fahrenheit - 32) * 5/9;

        System.out.println("A temperatura em Celcius é: " +celcius+"º");

        sc.close();
    }
}


// 12)  Escreva  um  algoritmo  para  ler  uma  temperatura  em  graus  Fahrenheit,  calcular  e  escrever  o  valor 
// correspondente em graus Celsius 