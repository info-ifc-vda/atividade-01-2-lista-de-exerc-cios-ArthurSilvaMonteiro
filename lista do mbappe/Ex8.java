import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: R$ ");
        double valorCompra = sc.nextDouble();

        System.out.print("Digite o valor pago: R$ ");
        double valorPago = sc.nextDouble();

        if (valorPago < valorCompra) {
            System.out.println("Valor pago insuficiente!");
        } else {
            double troco = valorPago - valorCompra;
            System.out.printf("Troco: R$ %.2f%n", troco);

            int centavos = (int) Math.round(troco * 100);

            int[] cedulas = {20000, 10000, 5000, 2000, 1000, 500, 200};
            String[] nomeCedulas = {"R$200", "R$100", "R$50", "R$20", "R$10", "R$5", "R$2"};

            int[] moedas = {100, 50, 25, 10, 5, 1};
            String[] nomeMoedas = {"R$1", "50 centavos", "25 centavos", "10 centavos", "5 centavos", "1 centavo"};

            int totalCedulas = 7;
            int totalMoedas = 6;

            System.out.println("\nDistribuição do troco:");

            for (int i = 0; i < totalCedulas; i++) {
                int quantidade = centavos / cedulas[i];
                if (quantidade > 0) {
                    System.out.println(quantidade + " x " + nomeCedulas[i]);
                    centavos %= cedulas[i];
                }
            }

            for (int i = 0; i < totalMoedas; i++) {
                int quantidade = centavos / moedas[i];
                if (quantidade > 0) {
                    System.out.println(quantidade + " x " + nomeMoedas[i]);
                    centavos %= moedas[i];
                }
            }
        }

        sc.close();
    }
}
