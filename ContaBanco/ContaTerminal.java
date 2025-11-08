package ContaBanco;

import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            int Numero;
            String Agencia;
            String NomeCliente;
            double Saldo;

            System.out.println("==== Bem-vindo ao Banco DIO ====");

            System.out.println("Digite o número da conta:");
            Numero = scan.nextInt();

            System.out.println("Digite o número da agência:");
            Agencia = scan.next();

            System.out.println("Digite o nome do cliente:");
            NomeCliente = scan.next();
            
            System.out.println("Digite o saldo da conta:");
            Saldo = scan.nextDouble();

            System.out.println("\"Olá " + NomeCliente + 
            ", obrigado por criar uma conta em nosso banco, sua agência é "+ Agencia + 
            ", conta  " + Numero + " e seu saldo " + Saldo + 
            " já está disponível para saque\".");
        }
        
    }
    
}
