package com.meuprojetobanco;

import java.util.Scanner;

/**
 * Classe principal que contém o método main e a lógica de execução.
 * Projeto: gerenciaBanco
 */
public class GerenciaBanco {

    // -------------------------------------------------------------------------
    // MÉTODO PARA EXIBIÇÃO DO MENU
    // -------------------------------------------------------------------------
    public static void exibirMenu() {
        System.out.println("=========================================");
        System.out.println("       MENU DE OPERAÇÕES BANCÁRIAS       ");
        System.out.println("=========================================");
        System.out.println("1 - Consultar Saldo");
        System.out.println("2 - Realizar Depósito");
        System.out.println("3 - Realizar Saque");
        System.out.println("0 - Encerrar Aplicação");
        System.out.println("=========================================");
        System.out.print("Escolha uma opção: ");
    }

    // -------------------------------------------------------------------------
    // MÉTODO PRINCIPAL (MAIN)
    // -------------------------------------------------------------------------
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome, sobrenome, cpf;
        int opcao;
        double valor;
        
        System.out.println("--- BEM-VINDO AO SISTEMA GERENCIA BANCO ---");
        
        // 1. Coleta de dados do usuário (inicialização dos atributos)
        System.out.print("Informe seu nome: ");
        nome = scanner.nextLine();
        System.out.print("Informe seu sobrenome: ");
        sobrenome = scanner.nextLine();
        System.out.print("Informe seu CPF: ");
        cpf = scanner.nextLine();

        // 2. INSTANCIAÇÃO da classe ContaBancaria
        // Criação do objeto 'minhaConta'
        ContaBancaria minhaConta = new ContaBancaria(nome, sobrenome, cpf);

        // 3. Estrutura de repetição do...while para manter a aplicação rodando
        do {
            exibirMenu();
            // Tratamento de erro básico para entrada não numérica
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1; // Opção inválida
            }

            // 4. Estrutura de decisão switch...case para tratar as escolhas
            switch (opcao) {
                case 1:
                    // Utiliza o método do objeto
                    minhaConta.consultarSaldo();
                    break;
                case 2:
                    System.out.print("Informe o valor para depósito: R$ ");
                    try {
                        valor = Double.parseDouble(scanner.nextLine());
                        minhaConta.depositar(valor); // Utiliza o método do objeto
                    } catch (NumberFormatException e) {
                        System.out.println("\nErro: Valor de depósito inválido.\n");
                    }
                    break;
                case 3:
                    System.out.print("Informe o valor para saque: R$ ");
                    try {
                        valor = Double.parseDouble(scanner.nextLine());
                        minhaConta.sacar(valor); // Utiliza o método do objeto
                    } catch (NumberFormatException e) {
                        System.out.println("\nErro: Valor de saque inválido.\n");
                    }
                    break;
                case 0:
                    System.out.println("\nObrigado por utilizar o Gerenciamento Bancário!");
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("\nOpção inválida. Tente novamente.\n");
            }
        } while (opcao != 0); // O loop continua até que o usuário escolha a opção 0
        
        // Fecha o scanner ao sair do loop
        scanner.close();
    }
}