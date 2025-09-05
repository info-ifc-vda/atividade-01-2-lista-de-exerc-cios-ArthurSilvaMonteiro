import java.util.Scanner;
public class Ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite o numero que deseja fazer a fatoração: ");
        int num = sc.nextInt();
        int fatorial = 1;

        for(int i = 1;i <= num; i++) {
            fatorial *= i;
        }

        System.out.println("A fatoração do número " +num+ " é: " + fatorial);
    }
}
