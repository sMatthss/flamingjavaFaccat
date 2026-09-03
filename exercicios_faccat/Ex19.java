package exercicios_faccat;
import java.util.Scanner;

public class Ex19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero1, numero2;

        System.out.print("Digite o primeiro valor: ");
        numero1 = sc.nextInt();
        System.out.print("Digite o segundo valor: ");
        numero2 = sc.nextInt();

        if (numero1 > numero2) {
            System.out.println("O maior número é: "+numero1);
        } else if(numero2 > numero1){
            System.out.println("O maior número é: "+numero2);
        } else{
            System.out.println("Os números são iguais!");
        }

        sc.close();
    }
}

// 19) Ler dois valores (considere que não serão lidos valores iguais) e escrever o maior deles.