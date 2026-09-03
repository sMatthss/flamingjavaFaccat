package exercicios_faccat;
import java.util.Scanner;

public class Ex16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte qtdMacas;
        double valorFinal;

        System.out.print("Digite a quantidade de maçãs que deseja comprar: ");
        qtdMacas = sc.nextByte();

        if (qtdMacas > 0 && qtdMacas <= 11){
            valorFinal = qtdMacas * 1.30;
            System.out.println("O valor pelas maçãs é: R$"+valorFinal);
        } else if (qtdMacas >= 12){
            valorFinal = qtdMacas * 1d;
            System.out.println("O valor pelas maçãs é: R$"+valorFinal);
        } else{
            System.out.println("Digite um valor valido!");
        }

        sc.close();
    }
}

// 16)  As  maçãs  custam  R$  1,30  cada  se  forem  compradas  menos  de  uma  dúzia,  e  R$  1,00  se  forem 
// compradas  pelo  menos  12.  Escreva  um  programa  que  leia  o  número  de  maçãs  compradas,  calcule  e 
// escreva o custo total da compra.