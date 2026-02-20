import service.ApiService;
import util.Conversor;
import util.Menu;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        ApiService apiService = new ApiService();
        Conversor conversor = new Conversor();

        while (true) {
            Menu.exibirMenu();
            int opcao = scanner.nextInt();

            if (opcao == 7) {
                System.out.println("Encerrando programa...");
                break;
            }

            System.out.print("Digite o valor: ");
            double valor = scanner.nextDouble();

            String moedaBase = Menu.getMoedaBase(opcao);
            String moedaDestino = Menu.getMoedaDestino(opcao);

            double taxa = apiService.buscarTaxa(moedaBase, moedaDestino);
            double resultado = conversor.converter(valor, taxa);

            System.out.println("Resultado: " + resultado + " " + moedaDestino);
            System.out.println("----------------------------------");
        }

        scanner.close();
    }
}
