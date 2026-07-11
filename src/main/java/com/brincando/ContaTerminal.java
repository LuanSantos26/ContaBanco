package com.brincando;

import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite o numero de sua agencia: ");
        int numeroAg = input.nextInt();
        System.out.println("Digite o digito de sua agencia:  ");
        String digitoAgencia = input.next();
        System.out.println("Digite o seu nome: ");
        input.nextLine();
        String nome = input.nextLine();
        System.out.println("Digite o seu saldo");
        double saldo = input.nextDouble();

        System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco.%n", nome);
        System.out.printf("Sua agencia é %d, conta %s e se saldo é R$ %.2f ja esta disponivel pra saque.", numeroAg, digitoAgencia, saldo);
    }
}