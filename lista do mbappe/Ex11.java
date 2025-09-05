import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 0;

        System.out.println("Digite valores positivos (0 ou negativo para encerrar):");

        while (true) {
            System.out.print("Digite um numero: ");
            int num = sc.nextInt();

            if (num <= 0) { 
                break;
            }

            if (contador % 20 == 0) {
                System.out.printf("%-10s %-10s %-15s%n", "Valor", "Cubo", "Raiz Quadrada");
                System.out.println("------------------------------------------");
            }

            double cubo = num * num * num;
            double raiz = Math.sqrt(num);

            System.out.printf("%-10d %-10.0f %-15.4f%n", num, cubo, raiz);

            contador++;
        }

        System.out.println("Programa encerrado.");
        sc.close();
    }
}