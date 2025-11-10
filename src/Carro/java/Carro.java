package Carro.java;

import Veiculo.java.Veiculo;

public class Carro extends Veiculo {
    private int numeroDePortas;

    public Carro(String placa, String marca, String modelo, int ano, int numeroDePortas) {
        super(placa, marca, modelo, ano);
        this.numeroDePortas = numeroDePortas;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Carro -> Placa: " + getPlaca() + ", Marca: " + getMarca() +
                ", Modelo: " + getModelo() + ", Ano: " + getAno() +
                ", Portas: " + numeroDePortas);
    }
}
