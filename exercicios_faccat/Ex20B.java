package exercicios_faccat;
import java.util.Scanner;

public class Ex20B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero1, numero2;

        System.out.print("Digite o primeiro valor: ");
        numero1 = sc.nextInt();
        System.out.print("Digite o segundo valor: ");
        numero2 = sc.nextInt();

        if (numero1 > numero2) {
            System.out.println("A ordem crescente dos números é: "+numero1+", "+numero2);
        } else if(numero2 > numero1){
            System.out.println("A ordem crescente dos números é: "+numero2+", "+numero1);
        } else{
            System.out.println("Os números são iguais!");
        }

        sc.close();
    }
}

// 20) Ler dois valores (considere que não serão lidos valores iguais) e escrevê-los em ordem decrescente.