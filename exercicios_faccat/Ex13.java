package exercicios_faccat;
import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nota1, nota2, nota3, mediaFinal;

        System.out.println("---Sistema para calcular a média do aluno---");
        System.out.print("Digite a primeira nota: ");
        nota1 = sc.nextInt();
        System.out.print("Digite a segunda nota: ");
        nota2 = sc.nextInt();
        System.out.print("Digite a terceira nota: ");
        nota3 = sc.nextInt();

        mediaFinal = ((nota1 * 2) + (nota2 * 3) + (nota3 * 5)) / 10;

        System.out.println("A media final do aluno é: "+mediaFinal);

        sc.close();
    }
}

// 13)  Faça  um  algoritmo  que  leia  três  notas  de  um  aluno,  calcule  e  escreva  a  média  final  deste  aluno. 
// Considerar que a média é ponderada e que o peso das notas é 2, 3 e 5.