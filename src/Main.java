import Services.ApartamentoService;
import Services.CasaService;
import Services.ImoveisService;
import Services.ProprietarioService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProprietarioService proprietarioService = new ProprietarioService(scanner);
        ImoveisService imoveisService = new ImoveisService(scanner, proprietarioService);
        CasaService casaService = new CasaService(scanner, proprietarioService, imoveisService);
        ApartamentoService apartamentoService = new ApartamentoService(scanner, proprietarioService, imoveisService);

        int opcao;
        do {
            System.out.println("\n<---- MENU PRINCIPAL ---->");
            System.out.println("1 - Cadastrar proprietário");
            System.out.println("2 - Listar proprietários");
            System.out.println("3 - Listar imóveis");
            System.out.println("4 - Cadastrar casa");
            System.out.println("5 - Cadastrar apartamento");
            System.out.println("6 - Deletar Imóvel da lista");
            System.out.println("7 - Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> proprietarioService.cadastrarProprietario();
                case 2 -> proprietarioService.listarProprietarios();
                case 3 -> imoveisService.listarImoveis();
                case 4 -> casaService.cadastrarCasa();
                case 5 -> apartamentoService.cadastrarApartamento();
                case 6 -> imoveisService.deletarImovel();
                case 7 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 7);

        scanner.close();

    }
}
