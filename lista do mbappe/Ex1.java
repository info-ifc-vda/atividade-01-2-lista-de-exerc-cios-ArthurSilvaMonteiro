import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número de horas trabalhadas: ");
        int horasTrabalhadas = scanner.nextInt();

        System.out.print("Digite o valor da hora trabalhada: ");
        double valorHora = scanner.nextDouble();

        double salarioBruto = horasTrabalhadas * valorHora;

         double imposto = salarioBruto * 0.30;

         double salarioLiquido = salarioBruto - imposto;

         System.out.println("\n---Resultado ---");
         System.out.println("Salário Bruto: R$ " +salarioBruto);
         System.out.println("Imposto (30%): R$ " +imposto);
         System.out.println("Salário a receber: R$ " + salarioLiquido);

         scanner.close();
    }
}
