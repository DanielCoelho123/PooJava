package org.example.estacionamento;

import java.util.ArrayList;

public class Estacionamento {
    private String nome;
    private int capacidade;
    private ArrayList<Veiculo> veiculos = new ArrayList<>();
    private static final double TAXA_EXTRA = 2.00; // por hora excedente

    public Estacionamento(String nome, int capacidade) {
        this.nome = nome;
        this.capacidade = capacidade;
    }

    public boolean registrarEntrada(Veiculo v) {
        if (veiculos.size() >= capacidade) {
            System.out.println("Estacionamento cheio! Capacidade: " + capacidade);
            return false;
        }
        veiculos.add(v);
        System.out.println("Veículo " + v.getPlaca() + " registrado.");
        return true;
    }

    public void registrarSaida(String placa, int horas) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                v.setHorasEstacionado(horas);
                System.out.println("Saída registrada:");
                v.exibir();
                veiculos.remove(v);
                return;
            }
        }
        System.out.println("Veículo não encontrado: " + placa);
    }

    public void listarVeiculos() {
        System.out.println("\n=== " + nome + " (" + veiculos.size() + "/" + capacidade + ") ===");
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo no momento.");
            return;
        }
        for (Veiculo v : veiculos) {
            System.out.println("  " + v.getPlaca() + " — " + v.getTipo());
        }
    }

    public double faturamentoDia() {
        double total = 0;
        for (Veiculo v : veiculos) total += v.calcularTarifa();
        return total;
    }
}
