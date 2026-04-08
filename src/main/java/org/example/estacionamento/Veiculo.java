package org.example.estacionamento;

public class Veiculo {
    private String placa;
    private String tipo; // CARRO, MOTO, CAMINHAO
    private int horasEstacionado;

    public Veiculo(String placa, String tipo) {
        this.placa = placa;
        this.tipo = tipo.toUpperCase();
    }

    public String getPlaca() { return placa; }
    public String getTipo() { return tipo; }
    public int getHorasEstacionado() { return horasEstacionado; }
    public void setHorasEstacionado(int horas) { this.horasEstacionado = horas; }

    public double calcularTarifa() {
        double tarifaHora = switch (tipo) {
            case "MOTO" -> 3.00;
            case "CAMINHAO" -> 10.00;
            default -> 5.00; // CARRO
        };
        return tarifaHora * horasEstacionado;
    }

    public void exibir() {
        System.out.printf("Placa: %s | Tipo: %s | Horas: %d | Total: R$ %.2f%n",
                placa, tipo, horasEstacionado, calcularTarifa());
    }
}
