package GerenciadorVeiculos.java;

import Veiculo.java.Veiculo;

import java.util.ArrayList;

public class GerenciadorVeiculos {
    private ArrayList<Veiculo> veiculos = new ArrayList<>();

    public void adicionarVeiculo(Veiculo v) {
        veiculos.add(v);
        System.out.println("✅ Veículo adicionado com sucesso!");
    }

    public void listarVeiculos() {
        if (veiculos.isEmpty()) {
            System.out.println("⚠️ Nenhum veículo cadastrado.");
        } else {
            for (Veiculo v : veiculos) {
                v.exibirInformacoes(); // Polimorfismo em ação!
            }
        }
    }

    public Veiculo buscarPorPlaca(String placa) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    public void removerVeiculo(String placa) {
        Veiculo v = buscarPorPlaca(placa);
        if (v != null) {
            veiculos.remove(v);
            System.out.println("✅ Veículo removido!");
        } else {
            System.out.println("❌ Veículo não encontrado.");
        }
    }
}
