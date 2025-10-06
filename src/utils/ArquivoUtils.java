package utils;

import java.io.*;
import java.util.List;
import veiculo.Veiculo;
import condutor.Condutor;

public class ArquivoUtils {

    public static void salvarDados(List<Condutor> condutores) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("dados_veiculos.txt"))) {
            for (Condutor condutor : condutores) {
                writer.write("Condutor: " + condutor.getNome());
                writer.newLine();
                for (Veiculo veiculo : condutor.getVeiculos()) {
                    writer.write("Veículo: " + veiculo.getModelo() + " - " + veiculo.getPlaca());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void lerDados() {
        try (BufferedReader reader = new BufferedReader(new FileReader("dados_veiculos.txt"))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
