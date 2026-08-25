package exercicios_faccat;
import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        float salarioAtual, percentual, salarioNovo;

        System.out.println("---Sistema de reajuste salárial---");
        System.out.print("Digite o salario atual: ");
        salarioAtual = sc.nextFloat();
        System.out.print("Digite a % de reajuste do salário: ");
        percentual = sc.nextFloat();
        
        salarioNovo = salarioAtual * (percentual/100 + 1);

        System.out.println("O salario com reajuste é: "+salarioNovo);

        sc.close();
    }
}

// 9) Escreva um algoritmo para ler o salário mensal atual de um funcionário e o percentual de reajuste. 
// Calcular e escrever o valor do novo salário. 