package veiculo;

public class Moto extends Veiculo {
    
    public Moto(String placa, String modelo, String marca, int ano) {
        super(placa, modelo, marca, ano);
    }

    public void empinar() {
        System.out.println("Moto empinada!");
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Tipo: Moto");
    }
}
