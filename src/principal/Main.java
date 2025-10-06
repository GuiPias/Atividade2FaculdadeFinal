package principal;

import veiculo.Veiculo;
import veiculo.Carro;
import veiculo.Moto;
import condutor.Condutor;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Condutor> condutores = new ArrayList<>();
    private static List<Veiculo> veiculos = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            // Menu inicial
            System.out.println("\nMenu:");
            System.out.println("1 - Cadastrar Veículo");
            System.out.println("2 - Cadastrar Condutor");
            System.out.println("3 - Associar Veículo a um Condutor");
            System.out.println("4 - Exibir Condutores e seus Veículos");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();  // Limpar o buffer do scanner

            switch (opcao) {
                case 1:
                    // Cadastrar Veículo
                    cadastrarVeiculo(scanner);
                    break;

                case 2:
                    // Cadastrar Condutor
                    cadastrarCondutor(scanner);
                    break;

                case 3:
                    // Associar Veículo a um Condutor
                    associarVeiculo(scanner);
                    break;

                case 4:
                    // Exibir Condutores e seus Veículos
                    exibirCondutores();
                    break;

                case 5:
                    System.out.println("Saindo...");
                    return;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrarVeiculo(Scanner scanner) {
        System.out.println("\nEscolha o tipo de veículo:");
        System.out.println("1 - Carro");
        System.out.println("2 - Moto");
        System.out.print("Escolha a opção: ");
        int tipoVeiculo = scanner.nextInt();
        scanner.nextLine();  // Limpar o buffer

        if (tipoVeiculo == 1) {
            // Cadastrar Carro
            cadastrarCarro(scanner);
        } else if (tipoVeiculo == 2) {
            // Cadastrar Moto
            cadastrarMoto(scanner);
        } else {
            System.out.println("Opção inválida.");
        }
    }

    private static void cadastrarCarro(Scanner scanner) {
        System.out.print("Digite a placa do carro: ");
        String placaCarro = scanner.nextLine();
        System.out.print("Digite o modelo do carro: ");
        String modeloCarro = scanner.nextLine();
        System.out.print("Digite a marca do carro: ");
        String marcaCarro = scanner.nextLine();
        System.out.print("Digite o ano do carro: ");
        int anoCarro = scanner.nextInt();
        scanner.nextLine();  // Limpar o buffer

        Carro carro = new Carro(placaCarro, modeloCarro, marcaCarro, anoCarro);
        veiculos.add(carro);
        System.out.println("Carro cadastrado com sucesso!");
    }

    private static void cadastrarMoto(Scanner scanner) {
        System.out.print("Digite a placa da moto: ");
        String placaMoto = scanner.nextLine();
        System.out.print("Digite o modelo da moto: ");
        String modeloMoto = scanner.nextLine();
        System.out.print("Digite a marca da moto: ");
        String marcaMoto = scanner.nextLine();
        System.out.print("Digite o ano da moto: ");
        int anoMoto = scanner.nextInt();
        scanner.nextLine();  // Limpar o buffer

        Moto moto = new Moto(placaMoto, modeloMoto, marcaMoto, anoMoto);
        veiculos.add(moto);
        System.out.println("Moto cadastrada com sucesso!");
    }

    private static void cadastrarCondutor(Scanner scanner) {
        System.out.print("Digite o nome do condutor: ");
        String nomeCondutor = scanner.nextLine();
        System.out.print("Digite o documento do condutor: ");
        String documentoCondutor = scanner.nextLine();

        Condutor condutor = new Condutor(nomeCondutor, documentoCondutor);
        condutores.add(condutor);
        System.out.println("Condutor cadastrado com sucesso!");
    }

    private static void associarVeiculo(Scanner scanner) {
        // Escolher o condutor existente
        if (condutores.isEmpty()) {
            System.out.println("Nenhum condutor cadastrado. Crie um condutor primeiro.");
            return;
        }

        System.out.println("\nEscolha o condutor:");
        for (int i = 0; i < condutores.size(); i++) {
            System.out.println((i + 1) + " - " + condutores.get(i).getNome());
        }
        System.out.print("Escolha o condutor: ");
        int escolhaCondutor = scanner.nextInt();
        scanner.nextLine();  // Limpar o buffer

        if (escolhaCondutor < 1 || escolhaCondutor > condutores.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Condutor condutorEscolhido = condutores.get(escolhaCondutor - 1);

        // Escolher o veículo a ser associado
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado. Crie um veículo primeiro.");
            return;
        }

        System.out.println("\nEscolha o veículo a ser associado:");
        for (int i = 0; i < veiculos.size(); i++) {
            System.out.println((i + 1) + " - " + veiculos.get(i).getModelo() + " - " + veiculos.get(i).getPlaca());
        }
        System.out.print("Escolha o veículo: ");
        int escolhaVeiculo = scanner.nextInt();
        scanner.nextLine();  // Limpar o buffer

        if (escolhaVeiculo < 1 || escolhaVeiculo > veiculos.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Veiculo veiculoEscolhido = veiculos.get(escolhaVeiculo - 1);
        condutorEscolhido.adicionarVeiculo(veiculoEscolhido);
        System.out.println("Veículo associado com sucesso ao condutor!");
    }

    private static void exibirCondutores() {
        if (condutores.isEmpty()) {
            System.out.println("Nenhum condutor cadastrado.");
            return;
        }

        System.out.println("\nLista de Condutores e seus Veículos:");
        for (Condutor condutor : condutores) {
            condutor.exibirDetalhes();
        }
    }
}
