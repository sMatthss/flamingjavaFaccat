package exercicios_faccat;
import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double valorVendas, salarioFunc, salarioFinal, comissaoCarros;
        int carrosVendidos;

        System.out.println("---Sistema para calcular salario final---");
        System.out.print("Digite o salario fixo do funcionario: ");
        salarioFunc = sc.nextDouble();
        System.out.print("Digite a quantidade de carros vendidos pelo funcionario: ");
        carrosVendidos = sc.nextInt();
        System.out.print("Digite quanto de comissão o funcionario recebe por carro: ");
        comissaoCarros = sc.nextDouble();
        System.out.print("Digite quantos reais o funcionario vendeu em carros: ");
        valorVendas = sc.nextDouble();

        salarioFinal = salarioFunc + (carrosVendidos * comissaoCarros) + (valorVendas * 5/100);

        System.out.println("O salário final do funcionário é: "+ salarioFinal);

        sc.close();
    }
}

// 11)  Uma revendedora de carros usados paga a seus funcionários vendedores um salário fixo por mês, 
// mais  uma  comissão  também  fixa  para  cada  carro  vendido  e  mais  5%  do  valor  das  vendas  por  ele 
// efetuadas. Escrever um algoritmo que leia o número de  carros por  ele vendidos, o valor total de suas 
// vendas, o salário fixo e o valor que ele recebe por carro vendido. Calcule e escreva o salário final do 
// vendedor. 