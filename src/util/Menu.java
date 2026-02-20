package util;

public class Menu {

    public static void exibirMenu() {
        System.out.println("===== CONVERSOR DE MOEDAS =====");
        System.out.println("1 - USD para BRL");
        System.out.println("2 - BRL para USD");
        System.out.println("3 - EUR para BRL");
        System.out.println("4 - BRL para EUR");
        System.out.println("5 - USD para EUR");
        System.out.println("6 - EUR para USD");
        System.out.println("7 - Ver histórico");
        System.out.print("Escolha uma opção: ");
    }

    public static String getMoedaBase(int opcao) {
        switch (opcao) {
            case 1:
            case 5:
                return "USD";
            case 2:
            case 4:
                return "BRL";
            case 3:
            case 6:
                return "EUR";
            default:
                return "";
        }
    }

    public static String getMoedaDestino(int opcao) {
        switch (opcao) {
            case 1:
            case 3:
                return "BRL";
            case 2:
            case 6:
                return "USD";
            case 4:
            case 5:
                return "EUR";
            default:
                return "";
        }
    }
}