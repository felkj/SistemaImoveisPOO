package Modelos;

public class Apartamento extends Imovel {

    public Apartamento(String endereco, int numero, boolean alugado, int valorAluguel, Proprietario proprietario) {
        this.endereco = endereco;
        this.numero = numero;
        this.alugado = alugado;
        this.valorAluguel = valorAluguel;
        this.proprietario = proprietario;
    }

    @Override
    public String toString() {
        return "Modelos.Apartamento {\n" +
                "  endereco = '" + endereco + "',\n" +
                "  numero = " + numero + ",\n" +
                "  valorAluguel = " + valorAluguel + ",\n" +
                "  proprietario = " + proprietario.getNome() + "\n" +
                '}';
    }

    @Override
    public boolean estaAlugado() {
        if(!alugado){
            System.out.println("O apartamento de "+ numero+ " não está alugado.");
            return alugado;
        }
        System.out.println("O apartamento de "+ numero+" está alugado.");
        return alugado;
    }
}
