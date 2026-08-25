package exercicios_faccat;
import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double carroFabrica, valorFinal;

        System.out.println("---Calcular o valor final do carro de fabrica---");
        System.out.print("Digite o valor bruto do carro: ");
        carroFabrica = sc.nextDouble();

        valorFinal = carroFabrica + (carroFabrica * 0.28) + (carroFabrica * 0.45);

        System.out.println("O custo final do carro para o consumidor é: "+valorFinal+"R$");

        sc.close();
    }
}

// 10)  O  custo  de  um  carro  novo  ao  consumidor  é  a  soma  do  custo  de  fábrica  com  a  porcentagem  do 
// distribuidor e dos impostos (aplicados ao custo de fábrica). Supondo que o percentual do distribuidor 
// seja  de  28%  e  os  impostos  de  45%,  escrever  um  algoritmo  para  ler  o  custo  de  fábrica  de  um  carro, 
// calcular e escrever o custo final ao consumidor.