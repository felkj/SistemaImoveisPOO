package Services;

import Modelos.Apartamento;
import Modelos.Casa;
import Modelos.Imovel;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ImoveisService {
    protected final List<Imovel> imoveis = new ArrayList<>();
    private final Scanner scanner;


    public ImoveisService(Scanner scanner, ProprietarioService proprietarioService) {
        this.scanner = scanner;

        imoveis.add(new Casa("Rua Arlindo Nogueira", 600, true, 2400, proprietarioService.proprietarios.get(0)));
        imoveis.add(new Casa("Avenida Governador José Malcher", 2000, false, 1400, proprietarioService.proprietarios.get(1)));
        imoveis.add(new Casa("Rua Arlindo Nogueira", 80, true, 3000, proprietarioService.proprietarios.get(2)));

        imoveis.add(new Apartamento("Rua Arlindo Nogueira", 600, true, 2400, proprietarioService.proprietarios.get(0)));
        imoveis.add(new Apartamento("Avenida Governador José Malcher", 2000, false, 1400, proprietarioService.proprietarios.get(1)));
        imoveis.add(new Apartamento("Rua Arlindo Nogueira", 80, true, 3000, proprietarioService.proprietarios.get(2)));

    }
    public void listarImoveis() {


        if (imoveis.isEmpty()) {
            System.out.println("\nNenhum imóvel cadastrado.");
            return;
        }
        int opcao;
        do {
            System.out.println("\n=== Lista de Imóveis ===");
            for (int i = 0; i < imoveis.size(); i++) {
                System.out.println((i + 1) + " - " + imoveis.get(i));
            }
            System.out.println("1 - Calcular aluguel.");
            System.out.println("2 - Ver contato do proprietario.");
            System.out.println("3 - Verificar se está alugado.");
            System.out.println("4 - Voltar para o menu principal.");

            opcao = scanner.nextInt();
            Imovel imovel = null;
            if(!(opcao == 4)){
                System.out.println("Selecione o número do imóvel na lista.");
                int numeroImovelLista = scanner.nextInt();
                if(numeroImovelLista < 1 || numeroImovelLista > imoveis.size()){
                    System.out.println("Não existe esse número dentro da lista tente outro");
                }
                imovel = imoveis.get(numeroImovelLista - 1);
            }

            switch (opcao) {
                case 1 -> {
                    System.out.println("Digite a quantidade de meses que planeja ficar na estadia.");
                    System.out.println("(Acima de 10 meses promoção de 10% na mensalidade.)");
                    int meses = scanner.nextInt();
                    System.out.println(imovel.calcularAluguel(meses));
                }
                case 2 -> System.out.println(imovel.contatoProprietario());
                case 3 -> System.out.println(imovel.estaAlugado());
                case 4 -> System.out.println("Voltando ao menu principal.");

            }
        } while (opcao != 4);

    }
    public void deletarImovel() {
        if (imoveis.isEmpty()) {
            System.out.println("\nNenhum imóvel cadastrado.");
            return;
        }
            System.out.println("\n=== Lista de Imóveis ===");
            for (int i = 0; i < imoveis.size(); i++) {
                System.out.println((i + 1) + " - " + imoveis.get(i));
            }
        System.out.print("Selecione o número do imóvel na lista para deletar: ");
        int indice = scanner.nextInt();
        scanner.nextLine();

        if (indice < 1 || indice > imoveis.size()) {
            System.out.println("Número inválido!");
            return;
        }
        imoveis.remove(indice - 1 );
        System.out.println("Imóvel removido com sucesso!");
    }
}
