import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        int[] vetor1 = new int[10];
        int[] vetor2 = new int[10];
        int[] resultado = new int[20];
        int k = 0;

        System.out.println("Digite 10 números para o primeiro vetor:");
        for (int i = 0; i < 10; i++) {
            vetor1[i] = sc.nextInt();
        }

        System.out.println("Digite 10 números para o segundo vetor:");
        for (int i = 0; i < 10; i++) {
            vetor2[i] = sc.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            boolean existe = false;
            for (int j = 0; j < 10; j++) {
                if (vetor1[i] == vetor2[j]) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                resultado[k] = vetor1[i];
                k++;
            }
        }

        for (int i = 0; i < 10; i++) {
            boolean existe = false;
            for (int j = 0; j < 10; j++) {
                if (vetor2[i] == vetor1[j]) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                resultado[k] = vetor2[i];
                k++;
            }
        }

        System.out.println("Vetor dos números não comuns:");
        for (int i = 0; i < k; i++) {
            System.out.print(resultado[i] + " ");
        }

        sc.close();
    }
}