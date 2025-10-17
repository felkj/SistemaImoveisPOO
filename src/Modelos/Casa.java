package Modelos;

public class Casa extends Imovel {

    public Casa(String endereco, int numero, boolean alugado, int valorAluguel, Proprietario proprietario) {
        this.endereco = endereco;
        this.numero = numero;
        this.alugado = alugado;
        this.valorAluguel = valorAluguel;
        this.proprietario = proprietario;
    }

    @Override
    public String toString() {
        return "Modelos.Casa {\n" +
                "  endereco =' " + endereco + "',\n" +
                "  numero = " + numero + ",\n" +
                "  valorAluguel = " + valorAluguel + ",\n" +
                "  proprietario = " + proprietario.getNome() + "\n" +
                '}';
    }

    @Override
    public boolean estaAlugado() {
        if(!alugado){
            System.out.println("A casa está disponível");
            return alugado;
        }
        System.out.println("A casa está alugada.");
        return alugado;
    }
}
