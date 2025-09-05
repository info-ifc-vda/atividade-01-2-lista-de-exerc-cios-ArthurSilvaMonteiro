import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int codProduto, quantidade;
        double precoUnitario = 0, precoTotal, desconto, precoFinal;

        System.out.print("Digite o codigo do produto");
        codProduto = sc.nextInt();

        System.out.print("Digite a quantidade que foi comprada do produto");
        quantidade = sc.nextInt();

        if ((codProduto >= 1) && (codProduto <= 10)) {
            precoUnitario = 10;
        }
        else if ((codProduto >= 11) && (codProduto <=20)) {
            precoUnitario = 15;
        }
        else if ((codProduto >= 21) && (codProduto <= 30)) {
            precoUnitario = 20;
        }
        else if ((codProduto >= 31) && (codProduto <= 40)) {
            precoUnitario = 40; 
        }
        else {
            System.out.println("Codigo invalido");
            sc.close();
            return;
        }

        precoTotal = precoUnitario * quantidade;

        if (precoTotal < 250) {
            desconto = precoTotal * 0.05;
        }
        else if ((precoTotal >= 250) && (precoTotal <= 500)){
            desconto = precoTotal * 0.10;
        }
        else{
            desconto = precoTotal *  0.15;
        }
        
        precoFinal = precoTotal - desconto;

        System.out.println("Preço unitario: R$ "+ precoUnitario);
        System.out.println("Preço total: R$ "+ precoTotal);
        System.out.println("Desconto: R$ "+ desconto);
        System.out.println("Preço final: R$ "+ precoFinal);

        sc.close();
    }

}
