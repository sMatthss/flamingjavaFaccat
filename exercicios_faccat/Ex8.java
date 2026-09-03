package exercicios_faccat;
import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double votosBrancos, votosNulos, votosValidos, votosTotais, percentualBrancos, percentualNulos, percentualValidos;

        System.out.println("---Sistema de votos---");
        System.out.print("Digite a quantidade de votos brancos: ");
        votosBrancos = sc.nextDouble();
        System.out.print("Digite a quantidade de votos nulos: ");
        votosNulos = sc.nextDouble();
        System.out.print("Digite a quantidade de votos validos: ");
        votosValidos = sc.nextDouble();

        votosTotais = votosBrancos + votosNulos + votosValidos;

        percentualBrancos = (votosBrancos / votosTotais) * 100;
        percentualNulos = (votosNulos / votosTotais) * 100;
        percentualValidos = (votosValidos / votosTotais) * 100;

        System.out.println("O número total de eleitores é: "+votosTotais);
        System.out.println("Percentual votos brancos: "+percentualBrancos+"%");
        System.out.println("Percentual votos nulos: "+percentualNulos+"%");
        System.out.println("Percentual votos validos: "+percentualValidos+"%");
       
        sc.close();
    }
}

// 8)  Escreva  um  algoritmo  para  ler  o  número  total  de  eleitores  de  um  município,  o  número  de  votos 
// brancos, nulos e válidos. Calcular e escrever o percentual que cada um representa em relação ao total 
// de eleitores.