package Main.java;

import Caminhao.java.Caminhao;
import Carro.java.Carro;
import GerenciadorVeiculos.java.GerenciadorVeiculos;
import Veiculo.java.Veiculo;
import Moto.java.Moto;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GerenciadorVeiculos gerenciador = new GerenciadorVeiculos();
        int opcao;

        do {
            System.out.println("\n=== Sistema de Gerenciamento de Veículos ===");
            System.out.println("1. Adicionar veículo");
            System.out.println("2. Listar veículos");
            System.out.println("3. Buscar veículo por placa");
            System.out.println("4. Remover veículo");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpa buffer

            switch (opcao) {
                case 1 -> {
                    System.out.println("Qual tipo de veículo? (1-Carro, 2-Moto, 3-Caminhão): ");
                    int tipo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Placa: ");
                    String placa = sc.nextLine();
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Ano: ");
                    int ano = sc.nextInt();

                    switch (tipo) {
                        case 1 -> {
                            System.out.print("Número de portas: ");
                            int portas = sc.nextInt();
                            gerenciador.adicionarVeiculo(new Carro(placa, marca, modelo, ano, portas));
                        }
                        case 2 -> {
                            System.out.print("Cilindradas: ");
                            int cil = sc.nextInt();
                            gerenciador.adicionarVeiculo(new Moto(placa, marca, modelo, ano, cil));
                        }
                        case 3 -> {
                            System.out.print("Capacidade de carga (toneladas): ");
                            double carga = sc.nextDouble();
                            gerenciador.adicionarVeiculo(new Caminhao(placa, marca, modelo, ano, carga));
                        }
                        default -> System.out.println("Tipo inválido.");
                    }
                }
                case 2 -> gerenciador.listarVeiculos();
                case 3 -> {
                    System.out.print("Digite a placa: ");
                    String placa = sc.nextLine();
                    Veiculo v = gerenciador.buscarPorPlaca(placa);
                    if (v != null) v.exibirInformacoes();
                    else System.out.println("❌ Veículo não encontrado.");
                }
                case 4 -> {
                    System.out.print("Digite a placa para remover: ");
                    String placa = sc.nextLine();
                    gerenciador.removerVeiculo(placa);
                }
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
