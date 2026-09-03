package exercicios_faccat;
import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte numero;  

        System.out.print("Digite um numero: ");
        numero = sc.nextByte();

        if (numero < 10){
            System.out.println("É MENOR QUE 10");
        } else if (numero == 10){
            System.out.println("O SEU NUMERO é 10");
        } else{
            System.out.println("É MAIOR QUE 10");
        }

        sc.close();
    }
}

// 14)  Ler  um  valor  e  escrever  a  mensagem  É  MAIOR  QUE  10!  se  o  valor  lido  for  maior  que  10,  caso 
// contrário escrever NÃO É MAIOR QUE 10!