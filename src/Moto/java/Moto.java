package Moto.java;

import Veiculo.java.Veiculo;

public class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String placa, String marca, String modelo, int ano, int cilindradas) {
        super(placa, marca, modelo, ano);
        this.cilindradas = cilindradas;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Moto -> Placa: " + getPlaca() + ", Marca: " + getMarca() +
                ", Modelo: " + getModelo() + ", Ano: " + getAno() +
                ", Cilindradas: " + cilindradas);
    }
}
