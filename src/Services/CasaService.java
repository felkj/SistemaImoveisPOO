package Services;

import Modelos.Casa;
import Modelos.Proprietario;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CasaService {
    private final Scanner scanner;
    private final ProprietarioService proprietarioService;
    private final ImoveisService imoveisService;



    public CasaService(Scanner scanner, ProprietarioService proprietarioService, ImoveisService imoveisService) {
        this.scanner = scanner;
        this.proprietarioService = proprietarioService;
        this.imoveisService = imoveisService;
    }

    public void cadastrarCasa() {
        System.out.println("\n=== Cadastro de Casa ===");
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        System.out.print("Número: ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Está alugada? (Sim/Não): ");
        boolean alugado = scanner.nextLine().equalsIgnoreCase("Sim");

        System.out.print("Valor do aluguel: ");
        int valorAluguel = scanner.nextInt();
        scanner.nextLine();

        Proprietario prop = proprietarioService.escolherProprietario();
        if (prop == null) return;

        imoveisService.imoveis.add(new Casa(endereco, numero, alugado, valorAluguel, prop));
        System.out.println("Casa cadastrada com sucesso!");
    }
}
