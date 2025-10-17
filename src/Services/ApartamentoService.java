package Services;
import Modelos.Apartamento;
import Modelos.Proprietario;
import java.util.Scanner;

public class ApartamentoService {
    private final Scanner scanner;
    private final ProprietarioService proprietarioService;
    private final ImoveisService imoveisService;

    public ApartamentoService(Scanner scanner, ProprietarioService proprietarioService, ImoveisService imoveisService) {
        this.scanner = scanner;
        this.proprietarioService = proprietarioService;
        this.imoveisService = imoveisService;

    }

    public void cadastrarApartamento() {
        System.out.println("\n=== Cadastro de Apartamento ===");
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        System.out.print("Número: ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Está alugado? (Sim/Não): ");
        boolean alugado = scanner.nextLine().equalsIgnoreCase("Sim");

        System.out.print("Valor do aluguel: ");
        int valorAluguel = scanner.nextInt();
        scanner.nextLine();

        Proprietario prop = proprietarioService.escolherProprietario();
        if (prop == null) return;

        imoveisService.imoveis.add(new Apartamento(endereco, numero, alugado, valorAluguel, prop));
        System.out.println("Apartamento cadastrado com sucesso!");
    }
}
