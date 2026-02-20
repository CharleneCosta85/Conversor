import model.Conversion;
import service.ApiService;
import service.HistoryService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ApiService apiService = new ApiService();
        HistoryService historyService = new HistoryService();

        int option;

        while (true) {

            System.out.println("\n===== CONVERSOR DE MOEDAS =====");
            System.out.println("1 - USD → BRL");
            System.out.println("2 - BRL → USD");
            System.out.println("3 - EUR → BRL");
            System.out.println("4 - BRL → EUR");
            System.out.println("5 - GBP → BRL");
            System.out.println("6 - BRL → GBP");
            System.out.println("7 - Ver histórico");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida.");
                continue;
            }

            if (option == 0) break;

            if (option == 7) {
                historyService.show();
                continue;
            }

            String from = "";
            String to = "";

            switch (option) {
                case 1 -> { from = "USD"; to = "BRL"; }
                case 2 -> { from = "BRL"; to = "USD"; }
                case 3 -> { from = "EUR"; to = "BRL"; }
                case 4 -> { from = "BRL"; to = "EUR"; }
                case 5 -> { from = "GBP"; to = "BRL"; }
                case 6 -> { from = "BRL"; to = "GBP"; }
                default -> {
                    System.out.println("Opção inválida.");
                    continue;
                }
            }

            System.out.print("Digite o valor: ");

            double value;

            try {
                value = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido.");
                continue;
            }

            try {

                double rate = apiService.getExchangeRate(from, to);
                double result = value * rate;

                System.out.printf("Resultado: %.2f %s\n", result, to);

                historyService.add(
                        new Conversion(from, to, value, result)
                );

            } catch (RuntimeException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Programa encerrado.");
    }
}