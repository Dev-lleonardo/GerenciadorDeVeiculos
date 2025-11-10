package Caminhao.java;

import Veiculo.java.Veiculo;

public class Caminhao extends Veiculo {
    private double capacidadeCarga;

    public Caminhao(String placa, String marca, String modelo, int ano, double capacidadeCarga) {
        super(placa, marca, modelo, ano);
        this.capacidadeCarga = capacidadeCarga;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Caminhão -> Placa: " + getPlaca() + ", Marca: " + getMarca() +
                ", Modelo: " + getModelo() + ", Ano: " + getAno() +
                ", Carga: " + capacidadeCarga + " toneladas");
    }
}
