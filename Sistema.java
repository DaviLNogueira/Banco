package banco;

import banco.exception.DepositoException;
import banco.exception.SacarException;

import java.util.Arrays;
import java.util.Scanner;

public class Sistema {

    static BancoBados banco = new BancoBados();
    static Scanner scanner = new Scanner(System.in);

    private static double lerDouble() {
        while (true) {
            try {
                String input = scanner.nextLine().replace(",", ".");
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Tente novamente: ");
            }
        }
    }

    private static int lerInteiro() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um número inteiro: ");
            }
        }
    }

    public static void main(String[] args) throws Exception {
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro();
            switch (opcao) {
                case 1 -> cadastrarConta();
                case 2 -> buscarConta();
                case 3 -> cadastrarUsuario();
                case 0 -> System.out.println("Sistema encerrado.");
                default -> System.out.println("Opção inválida.");
            }
            System.out.println();
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("\n===========Menu Principal==========");
        System.out.println("Caixa Economica Federal");
        System.out.println("1 - Nova Conta");
        System.out.println("2 - Acessar Conta");
        System.out.println("3 - Cadastrar Usuário");
        System.out.println("0 - Sair");
        System.out.print("Digite sua opção: ");
    }


    private static void cadastrarUsuario() throws Exception {
        System.out.print("Digite o CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();
        Usuario usuario = new Usuario(nome, cpf);
        banco.cadastrarUsuario(usuario);
        System.out.println("Usuário cadastrado com sucesso.");
    }

    private static void cadastrarConta() throws Exception {
        int opcao = -1;

        System.out.println("\n--- Cadastro de Conta ---");
        System.out.println("1 - Conta Poupança");
        System.out.println("2 - Conta Corrente");
        System.out.println("0 - Voltar");
        System.out.print("Escolha o tipo de conta: ");
        opcao = lerInteiro();

            try {
                if (opcao == 1 || opcao == 2) {
                    System.out.print("Digite o CPF: ");
                    String cpf = scanner.nextLine();

                    Usuario usuario = banco.buscarUsuario(cpf);//[ok]

                    Conta conta = null;
                    switch (opcao) {
                        case 1 -> conta = new ContaPoupanca(usuario);
                        case 2 -> conta = new ContaCorrente(usuario);
                    }

                    banco.armazenaRegistro(conta,usuario,"conta_");
                    //banco.adicionarConta(conta);
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
            System.out.println("Conta cadastrada com sucesso.");
    }

    private static void operacoesConta(Conta conta) {
        int opcao;
        do {
            System.out.println("\n");
            System.out.println(conta);
            System.out.println(conta);
            System.out.println(conta);
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Extrato");
            System.out.println("0 - Voltar");
            System.out.print("Digite a opção: ");

            opcao = lerInteiro();
            try {
                switch (opcao) {
                    case 1 -> {
                        System.out.print("Digite o valor para depósito: ");
                        double valor = lerDouble();

                        conta.depositar(valor);
                        System.out.println("Depósito realizado com sucesso.");
                    }
                    case 2 -> {
                        System.out.print("Digite o valor para saque: ");
                        double saque = lerDouble();
                        conta.sacar(saque);
                        System.out.println("Saque realizado com sucesso.");
                    }
                    case 3 -> conta.extrato();
                    case 0 -> System.out.println("Voltando ao menu principal.");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void buscarConta() {
        int numero;
        do {
            System.out.println("\n--- Acessar Conta ---");
            System.out.println("0 - Voltar para o menu principal.");
            //TODO : buscar por numero CPF
            System.out.print("Número da conta: ");
            numero = lerInteiro();

            if (numero != 0) {
                Conta conta = banco.buscarConta(numero);
                if (conta != null) {
                    operacoesConta(conta);
                } else {
                    System.out.println("Conta não encontrada.");
                }
            }
        } while (numero != 0);
    }
}
