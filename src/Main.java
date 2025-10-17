import Services.ApartamentoService;
import Services.CasaService;
import Services.ProprietarioService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ProprietarioService proprietarioService = new ProprietarioService(scanner);
        CasaService casaService = new CasaService(scanner, proprietarioService);
        ApartamentoService apartamentoService = new ApartamentoService(scanner, proprietarioService);

        int opcao;
        do {
            System.out.println("\n<---- MENU PRINCIPAL ---->");
            System.out.println("1 - Cadastrar proprietário");
            System.out.println("2 - Listar proprietários");
            System.out.println("3 - Cadastrar casa");
            System.out.println("4 - Listar casas");
            System.out.println("5 - Deletar casa");
            System.out.println("6 - Cadastrar apartamento");
            System.out.println("7 - Listar apartamentos");
            System.out.println("8 - Deletar apartamento");
            System.out.println("9 - Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> proprietarioService.cadastrarProprietario();
                case 2 -> proprietarioService.listarProprietarios();
                case 3 -> casaService.cadastrarCasa();
                case 4 -> casaService.listarCasas();
                case 5 -> casaService.deletarCasa();
                case 6 -> apartamentoService.cadastrarApartamento();
                case 7 -> apartamentoService.listarApartamentos();
                case 8 -> apartamentoService.deletarApartamento();
                case 9 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 9);

        scanner.close();

    }
}
