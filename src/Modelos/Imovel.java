package Modelos;

public abstract class Imovel {

    //Atributos
    protected String endereco;
    protected int numero;
    protected boolean alugado;
    protected int valorAluguel;
    public Proprietario proprietario;

    //Metodos
    public boolean estaAlugado() {
        return alugado;
    }
    public String contatoProprietario(){
        return proprietario.getTelefone();
    }

    public int calcularAluguel(int mes){
        if(mes > 10){
            int aluguelDesconto = (int) (mes * (valorAluguel * 0.9));
            System.out.println("Como o periodo de contratação ultrapassa os 10 meses");
            System.out.println("Você ganhou um desconto de 10% no valor da mensalidade");
            System.out.println("O Valor da mensalidade do aluguel ficou R$"+ valorAluguel * 0.9);
            System.out.print("Um total de: R$");
            return aluguelDesconto;
        }
        System.out.print("O Valor do aluguel ficou R$: ");
        return mes*valorAluguel;
    }

    //Getters e Setters
    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getNumero() {
        return numero;
    }
    public Proprietario getProprietario() {
        return proprietario;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isAlugado() {
        return alugado;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }
    public int getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(int valorAluguel) {
        this.valorAluguel = valorAluguel;
    }
}
