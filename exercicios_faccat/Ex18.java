package exercicios_faccat;
import java.util.Scanner;

public class Ex18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int anoAtual, anoNascimento;

        System.out.print("Digite o ano atual: ");
        anoAtual = sc.nextInt();
        System.out.print("Digite o ano em que nasceu: ");
        anoNascimento = sc.nextInt();

        if (anoAtual - anoNascimento < 18) {
            System.out.println("Você NÃO podera votar esse ano!!");
        } else{
            System.out.println("Você pode votar!");
        }

        sc.close();
    }
}

// 18)  Ler  o  ano  atual  e  o  ano  de  nascimento  de  uma  pessoa.  Escrever  uma  mensagem  que  diga  se  ela 
// poderá ou não votar este ano (não é necessário considerar o mês em que a pessoa nasceu)