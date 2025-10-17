package Services;

import Modelos.Proprietario;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProprietarioService {
    public final List<Proprietario> proprietarios = new ArrayList<>();
    private final Scanner scanner;

    public ProprietarioService(Scanner scanner) {
        this.scanner = scanner;

        // Dados iniciais
        proprietarios.add(new Proprietario("Marcos", "(11)99999-9999", "888.888.888-00"));
        proprietarios.add(new Proprietario("Michel", "(11)97777-7777", "844.444.444-00"));
        proprietarios.add(new Proprietario("Clécio", "(11)98888-8888", "855.555.555-00"));
    }

    public void cadastrarProprietario() {
        String continuar;
        do {
            System.out.println("\n=== Cadastro de Proprietário ===");
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            System.out.print("Telefone: ");
            String telefone = scanner.nextLine();
            System.out.print("CPF: ");
            String cpf = scanner.nextLine();

            proprietarios.add(new Proprietario(nome, telefone, cpf));
            System.out.println("Proprietário cadastrado com sucesso!");

            System.out.print("Deseja adicionar outro proprietário? (Sim / Não): ");
            continuar = scanner.nextLine();
        } while (continuar.equalsIgnoreCase("Sim"));
    }

    public void listarProprietarios() {
        System.out.println("\n=== Lista de Proprietários ===");
        if (proprietarios.isEmpty()) {
            System.out.println("Nenhum proprietário cadastrado.");
        } else {
            for (int i = 0; i < proprietarios.size(); i++) {
                Proprietario p = proprietarios.get(i);
                System.out.printf("%d - %s (%s)\n", i + 1, p.getNome(), p.getTelefone());
            }
        }
    }

    public Proprietario escolherProprietario() {
        listarProprietarios();
        System.out.print("Selecione o número do proprietário: ");
        int indice = scanner.nextInt();
        scanner.nextLine();

        if (indice < 1 || indice > proprietarios.size()) {
            System.out.println("Número inválido!");
            return null;
        }
        return proprietarios.get(indice - 1);
    }

    public List<Proprietario> getProprietarios() {
        return proprietarios;
    }
}
