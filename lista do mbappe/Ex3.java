import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite o primeiro ângulo do triângulo: ");
    int ang1 = sc.nextInt();
    
    System.out.print("Digite o segundo ângulo do triângulo: ");
    int ang2 = sc.nextInt();

    System.out.print("Digite o terceiro ângulo do triângulo: ");
    int ang3 = sc.nextInt();

    System.out.print("Digite o primiro lado do triângulo: ");
    double lado1 = sc.nextDouble();

    System.out.print("Digite o segundo lado do triângulo: ");
    double lado2 = sc.nextDouble();

    System.out.print("Digite o terceiro lado do triângulo: ");
    double lado3 = sc.nextDouble();


        if ((ang1 == 90) || (ang2 == 90) || (ang3 == 90)) {
        System.out.println("O triângulo é retângulo");
        }
        else if ((ang1 > 90) || (ang2 > 90) || (ang3 > 90)) {
            System.out.println("Otrinagulo e Obtusângulo");
        }
        else{
            System.out.println("o triângulo é Acutânagulo");
        }
        if ((lado1 == lado2) && (lado2 == lado3)) {
            System.out.println("o tirângulo é equilatero");
        }
        else if ((lado1 == lado2) || (lado2 == lado3) || lado1 == lado3) {
            System.out.println("O triângulo é isosceles");
        }
        else{
            System.out.println("O triângulo e escaleno");
        }

        sc.close();
    }
}