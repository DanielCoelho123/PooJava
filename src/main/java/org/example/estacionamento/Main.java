package org.example.estacionamento;

public class Main {
    public static void main(String[] args) {
        Estacionamento est = new Estacionamento("Park Central", 3);

        est.registrarEntrada(new Veiculo("ABC-1234", "CARRO"));
        est.registrarEntrada(new Veiculo("XYZ-9999", "MOTO"));
        est.registrarEntrada(new Veiculo("DEF-5678", "CAMINHAO"));

        est.listarVeiculos();

        est.registrarSaida("ABC-1234", 4);
        est.registrarSaida("XYZ-9999", 2);

        est.listarVeiculos();
    }
}
