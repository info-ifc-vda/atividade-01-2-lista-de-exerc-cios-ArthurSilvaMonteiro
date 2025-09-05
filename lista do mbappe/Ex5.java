import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int times = 5;
        int jogadores = 11;

        int jogadoreMenor18 = 0, jogadoreMais80Kg = 0, totalJogadores = times * jogadores;
        double somaAlturas = 0;

        for (int t = 1; t <= times; t++) {
            double somaIdadeTime = 0;

            System.out.println("\n--- Time " + t + " ---");

            for (int i = 1; i <= jogadores; i++) {
                System.out.print("Digite a idade do jogador " + i + ": ");
                int idade = Integer.parseInt(sc.nextLine());

                System.out.print("Digite o peso do jogador " + i + ": ");
                double peso = Double.parseDouble(sc.nextLine().replace(',', '.'));

                System.out.print("Digite a altura do jogador " + i + ": ");
                double altura = Double.parseDouble(sc.nextLine().replace(',', '.'));

                if (idade < 18) {
                    jogadoreMenor18++;
                }
                if (peso > 80) {
                    jogadoreMais80Kg++;
                }

                somaIdadeTime += idade;
                somaAlturas += altura;
            }

            double mediaIdadeTime = somaIdadeTime / jogadores;
            System.out.println("Média de idade do time " + t + ": " + mediaIdadeTime);
        }

        double mediaAlturas = somaAlturas / totalJogadores;
        double porcentagem80Kg = (jogadoreMais80Kg * 100.0) / totalJogadores;

        System.out.println("\n=== Estatísticas gerais ===");
        System.out.println("Quantidade de jogadores com menos de 18 anos: " + jogadoreMenor18);
        System.out.println("Média das alturas de todos os jogadores: " + mediaAlturas);
        System.out.println("Porcentagem de jogadores com mais de 80 Kg: " + porcentagem80Kg + "%");

        sc.close();
    }
}
