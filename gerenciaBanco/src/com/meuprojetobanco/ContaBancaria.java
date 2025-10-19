package com.meuprojetobanco;

/**
 * Classe para dados pessoais e operações bancárias.
 * Esta é a classe-objeto da aplicação.
 */
class ContaBancaria {
    // -------------------------------------------------------------------------
    // ATRIBUTOS (Dados da Conta)
    // -------------------------------------------------------------------------
    private String nome;
    private String sobrenome;
    private String cpf;
    private double saldo;

    // -------------------------------------------------------------------------
    // CONSTRUTOR (Usado para instanciar e inicializar o objeto)
    // -------------------------------------------------------------------------

    public ContaBancaria(String nome, String sobrenome, String cpf) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
        this.saldo = 0.0; // Saldo inicial sempre zero
        System.out.println("\n--- Conta de " + nome + " " + sobrenome + " criada com sucesso! ---\n");
    }

    // -------------------------------------------------------------------------
    // MÉTODOS (Operações Bancárias)
    // -------------------------------------------------------------------------

    public void consultarSaldo() {
        System.out.println("\n--- CONSULTA DE SALDO ---");
        System.out.printf("Titular: %s %s\n", this.nome, this.sobrenome);
        System.out.printf("Saldo Atual: R$ %.2f\n", this.saldo);
        System.out.println("-------------------------\n");
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.printf("\nDepósito de R$ %.2f realizado com sucesso.\n", valor);
            System.out.printf("Novo Saldo: R$ %.2f\n\n", this.saldo);
        } else {
            System.out.println("\nErro: O valor do depósito deve ser positivo.\n");
        }
    }

    public void sacar(double valor) {
        if (valor > 0) {
            if (this.saldo >= valor) {
                this.saldo -= valor;
                System.out.printf("\nSaque de R$ %.2f realizado com sucesso.\n", valor);
                System.out.printf("Novo Saldo: R$ %.2f\n\n", this.saldo);
            } else {
                System.out.println("\nErro: Saldo insuficiente para realizar esta operação.\n");
            }
        } else {
            System.out.println("\nErro: O valor do saque deve ser positivo.\n");
        }
    }
}