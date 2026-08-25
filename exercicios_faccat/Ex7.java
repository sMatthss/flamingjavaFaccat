package exercicios_faccat;
import java.util.Scanner;


public class Ex7 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int idadeAnos, idadeMeses, idadeDias, totalDias;

        System.out.println("---Idade expressa em dias---");
        System.out.print("Digite quantos anos tem: ");
        idadeAnos = sc.nextInt();
        System.out.print("Quantos meses tem: ");
        idadeMeses = sc.nextInt();
        System.out.print("Quantos dias tem: ");
        idadeDias = sc.nextInt();

        totalDias = (idadeAnos * 365) + (idadeMeses * 30) + idadeDias;

        System.out.println("Sua idade em dias é: "+totalDias);

        sc.close();
    }
}


// 7) Faça um algoritmo que leia a idade de uma pessoa expressa em anos, meses e dias e escreva a idade 
// dessa pessoa expressa apenas em dias. Considerar ano com 365 dias e mês com 30 dias.