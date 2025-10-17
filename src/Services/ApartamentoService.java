package Services;

import Modelos.Apartamento;
import Modelos.Casa;
import Modelos.Proprietario;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ApartamentoService {
    private final List<Apartamento> apartamentos = new ArrayList<>();
    private final Scanner scanner;
    private final ProprietarioService proprietarioService;

    public ApartamentoService(Scanner scanner, ProprietarioService proprietarioService) {
        this.scanner = scanner;
        this.proprietarioService = proprietarioService;

        apartamentos.add(new Apartamento("Rua Arlindo Nogueira", 600, true, 2400, proprietarioService.proprietarios.get(0)));
        apartamentos.add(new Apartamento("Avenida Governador José Malcher", 2000, false, 1400, proprietarioService.proprietarios.get(1)));
        apartamentos.add(new Apartamento("Rua Arlindo Nogueira", 80, true, 3000, proprietarioService.proprietarios.get(2)));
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

        apartamentos.add(new Apartamento(endereco, numero, alugado, valorAluguel, prop));
        System.out.println("Casa cadastrada com sucesso!");
    }

    public void listarApartamentos() {
        if (apartamentos.isEmpty()) {
            System.out.println("\nNenhuma casa cadastrada.");
            return;
        }
        int opcao;
        do {
            System.out.println("\n=== Lista de Casas ===");
            for (int i = 0; i < apartamentos.size(); i++) {
                System.out.println((i + 1) + " - " + apartamentos.get(i));
            }
            System.out.println("1 - Calcular aluguel.");
            System.out.println("2 - Ver contato do proprietario.");
            System.out.println("3 - Verificar se está alugado.");
            System.out.println("4 - Voltar para o menu principal.");

            opcao = scanner.nextInt();
            Apartamento apartamento = null;
            if(!(opcao == 4)){
                System.out.println("Selecione o número da casa na lista.");
                int numeroApeLista = scanner.nextInt();
                if(numeroApeLista < 1 || numeroApeLista > apartamentos.size()){
                    System.out.println("Não existe esse número dentro da lista, tente outro.");
                }
                apartamento = apartamentos.get(numeroApeLista - 1);
            }

            switch (opcao) {
                case 1 -> {
                    System.out.println("Digite a quantidade de meses que planeja ficar na estadia");
                    int meses = scanner.nextInt();
                    System.out.println(apartamento.calcularAluguel(meses));
                }
                case 2 -> System.out.println(apartamento.contatoProprietario());
                case 3 -> System.out.println(apartamento.estaAlugado());
                case 4 -> System.out.println("Voltando ao menu principal.");

            }
        } while (opcao != 4);
    }

    public void deletarApartamento() {
        listarApartamentos();
        System.out.print("Selecione o número da casa para deletar: ");
        int indice = scanner.nextInt();
        scanner.nextLine();

        if (indice < 1 || indice > apartamentos.size()) {
            System.out.println("Número inválido!");
            return;
        }
        apartamentos.remove(indice - 1);
        System.out.println("Apartamento removida com sucesso!");
    }
}
