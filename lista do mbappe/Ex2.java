import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor do Salario minimo: ");
        double salarioMinimo =sc.nextDouble();

        System.out.print("Digite a quantidade de quilowatts consumído: ");
        double quantKW = sc.nextDouble();

        double valorKW = salarioMinimo * 0.01;
        double valorTotal = valorKW *quantKW;

        System.out.println("\nValor de cada KW: R$ \n" + valorKW);
        System.out.println("Valor total a ser pago: R$ \n" + valorTotal);

        sc.close();
    }
    
}
