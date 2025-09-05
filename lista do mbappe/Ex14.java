import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] codigos = new int[10];
        double[] saldos = new double[10];

        System.out.println("=== Cadastro das contas ===");
        for (int i = 0; i < 10; i++) {
            int codigo;
            boolean existe;

            do {
                existe = false;
                System.out.print("Digite o código da conta " + (i+1) + ": ");
                codigo = sc.nextInt();

                for (int j = 0; j < i; j++) {
                    if (codigos[j] == codigo) {
                        existe = true;
                        System.out.println("Esse código já foi usado! Digite outro.");
                        break;
                    }
                }
            } while (existe);

            codigos[i] = codigo;

            System.out.print("Digite o saldo inicial da conta " + codigo + ": ");
            saldos[i] = sc.nextDouble();
        }

        int opcao;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Efetuar depósito");
            System.out.println("2 - Efetuar saque");
            System.out.println("3 - Consultar ativo bancário");
            System.out.println("4 - Finalizar programa");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.print("Digite o código da conta: ");
                int codigo = sc.nextInt();
                System.out.print("Digite o valor do depósito: ");
                double valor = sc.nextDouble();

                boolean encontrado = false;
                for (int i = 0; i < 10; i++) {
                    if (codigos[i] == codigo) {
                        saldos[i] += valor;
                        System.out.println("Depósito realizado! Novo saldo da conta " + codigo + ": " + saldos[i]);
                        encontrado = true;
                        break;
                    }
                }
                if (!encontrado) {
                    System.out.println("Conta não encontrada!");
                }

            } else if (opcao == 2) {
                System.out.print("Digite o código da conta: ");
                int codigo = sc.nextInt();
                System.out.print("Digite o valor do saque: ");
                double valor = sc.nextDouble();

                boolean encontrado = false;
                for (int i = 0; i < 10; i++) {
                    if (codigos[i] == codigo) {
                        encontrado = true;
                        if (saldos[i] >= valor) {
                            saldos[i] -= valor;
                            System.out.println("Saque realizado! Novo saldo da conta " + codigo + ": " + saldos[i]);
                        } else {
                            System.out.println("Saldo insuficiente!");
                        }
                        break;
                    }
                }
                if (!encontrado) {
                    System.out.println("Conta não encontrada!");
                }

            } else if (opcao == 3) {
                double soma = 0;
                for (int i = 0; i < 10; i++) {
                    soma += saldos[i];
                }
                System.out.println("Ativo bancário total: " + soma);

            } else if (opcao == 4) {
                System.out.println("Programa encerrado.");

            } else {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        sc.close();
    }
}