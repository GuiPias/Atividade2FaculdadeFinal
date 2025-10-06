package condutor;

import veiculo.Veiculo;
import java.util.ArrayList;
import java.util.List;

public class Condutor {
    private String nome;
    private String documento;
    private List<Veiculo> veiculos;

    public Condutor(String nome, String documento) {
        this.nome = nome;
        this.documento = documento;
        this.veiculos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    // Método para associar um veículo ao condutor
    public void adicionarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
    }

    // Exibe os detalhes do condutor e de seus veículos
    public void exibirDetalhes() {
        System.out.println("Nome: " + nome);
        System.out.println("Documento: " + documento);
        if (veiculos.isEmpty()) {
            System.out.println("Este condutor não possui veículos.");
        } else {
            System.out.println("Veículos:");
            for (Veiculo veiculo : veiculos) {
                veiculo.exibirDetalhes();
            }
        }
    }
}
