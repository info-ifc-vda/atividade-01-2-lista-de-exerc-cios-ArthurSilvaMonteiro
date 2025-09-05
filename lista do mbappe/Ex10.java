import java.util.Scanner;

public class Ex10 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int contadorPrimo = 0;

    for(int i = 1; i < 10; i++) {
        System.out.print("Digite o " +i+ "º numero");
        int n = sc.nextInt();

        if(n > 1) {
            boolean primo = true;
            for(int j = 2; j <= Math.sqrt(n); j++) {
                if (n %j == 0) {
                    primo = false;
                }
            }
            if (primo) {
                contadorPrimo++;
            }
        }
    }
    System.out.println("Quantidade de numeros primos digitados " +contadorPrimo);

    sc.close();
}    
}
