package calculapeso;

import java.util.Scanner;

public class CalculaPeso {

    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Solicita e lê o peso da pessoa (parte inteira)
        System.out.print("Digite o peso da pessoa em quilogramas (apenas a parte inteira): ");
        int pesoKg = scanner.nextInt();

        // Fecha o scanner
        scanner.close();

        // A. Calcula o peso da pessoa em gramas
        int pesoGramas = pesoKg * 1000;

        // B. Calcula o novo peso em gramas com 12% de aumento
        // O aumento de 12% é o mesmo que multiplicar por 1.12
        double novoPesoGramas = pesoGramas * 1.12;

        // Imprime os resultados
        System.out.println("\n--- Resultados ---");
        System.out.println("O peso da pessoa em gramas é: " + pesoGramas + " g");
        System.out.printf("O novo peso, se a pessoa engordar 12%%, será: %.0f g%n", novoPesoGramas);

    }

}
