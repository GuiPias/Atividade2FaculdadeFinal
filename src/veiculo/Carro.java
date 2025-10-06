package veiculo;

public class Carro extends Veiculo {
    
    public Carro(String placa, String modelo, String marca, int ano) {
        super(placa, modelo, marca, ano);
    }

    public void ligarArCondicionado() {
        System.out.println("Ar condicionado ligado.");
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Tipo: Carro");
    }
}
