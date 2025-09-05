import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetor1 = new int[10];
        int[] vetor2 = new int[5];

        System.out.println("Digite 10 números inteiros para o primeiro vetor:");
        for (int i = 0; i < 10; i++) {
            vetor1[i] = sc.nextInt();
        }

        System.out.println("Digite 5 números inteiros para o segundo vetor:");
        for (int i = 0; i < 5; i++) {
            vetor2[i] = sc.nextInt();
        }

        System.out.println("\n Primeiro vetor resultante (pares de vetor1 somados com todos de vetor2)");
        for (int i = 0; i < 10; i++) {
            if (vetor1[i] % 2 == 0) {
                for (int j = 0; j < 5; j++) {
                    int soma = vetor1[i] + vetor2[j];
                    System.out.println(vetor1[i] + " + " + vetor2[j] + " = " + soma);
                }
            }
        }

        System.out.println("\nSegundo vetor resultante (ímpares de vetor1 e seus divisores em vetor2)");
        for (int i = 0; i < 10; i++) {
            if (vetor1[i] % 2 != 0) { 
                int contDivisores = 0;
                for (int j = 0; j < 5; j++) {
                    if (vetor1[i] % vetor2[j] == 0) {
                        contDivisores++;
                    }
                }
                System.out.println("Número " + vetor1[i] + " tem " + contDivisores + " divisores no vetor2.");
            }
        }

        sc.close();
    }
}