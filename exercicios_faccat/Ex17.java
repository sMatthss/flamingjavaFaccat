package exercicios_faccat;
import java.util.Scanner;

public class Ex17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota1, nota2, media;
        

        System.out.print("Digite o valor da primeira nota do aluno: ");
        nota1 = sc.nextDouble();
        System.out.print("Digite o valor da segunda nota do aluno: ");
        nota2 = sc.nextDouble();

        media = (nota1 + nota2) / 2d;
        System.out.println("A média do aluno é: "+media);

        if (media >= 6){
            System.out.println("O aluno foi aprovado!");
        } else{
            System.out.println("O aluno NÃO foi aprovado!");
        }

        sc.close();
    }
}

// 17)  Ler  as  notas  da  1a.  e  2a.  avaliações  de  um  aluno.  Calcular  a  média  aritmética  simples  e  escrever 
// uma mensagem que diga se o aluno foi ou não aprovado (considerar que nota igual ou maior que 6 o 
// aluno é aprovado). Escrever também a média calculada. 