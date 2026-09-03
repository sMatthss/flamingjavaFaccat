package exercicios_faccat;
import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte numero;

        System.out.print("Digite um número: ");
        numero = sc.nextByte();

        if (numero >= 0){
            System.out.println("O número: "+numero+" é positivo!");
        } else{
            System.out.println("O número: "+numero+" é negativo!");
        }

        sc.close();
    }
}

// 15) Ler um valor e escrever se é positivo ou negativo (considere o valor zero como positivo).