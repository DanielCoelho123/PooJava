package org.example.exercicios;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Carro> carros = new ArrayList<>();

        carros.add(new Carro("Toyota", "Corolla", 2020, 95000.0));
        carros.add(new Carro("Honda", "Civic", 2019, 87000.0));
        carros.add(new Carro());

        for (Carro c : carros) {
            c.exibir();
            System.out.println("Idade: " + c.idadeDoCarro() + " anos");
            System.out.println("---");
        }

        Carro.imprimirTotal();
        System.out.println("Ano do primeiro carro da história: " + Carro.ANO_PRIMEIRO_CARRO);

        // Exercicio 10: escopo de variaveis
        // Variavel local — existe apenas dentro do bloco abaixo
        {
            int velocidade = 120;
            System.out.println("Velocidade (variavel local no bloco): " + velocidade);
        }
        // System.out.println(velocidade); // erro de compilacao: variavel fora de escopo

        // Variavel local no metodo
        String cor = "Vermelho";
        System.out.println("Cor (variavel local do metodo): " + cor);

        // Exercicio 11: primitivos sao passados por valor
        int km = 50000;
        dobrarValor(km);
        System.out.println("km apos chamada ao metodo (nao muda): " + km);
    }

    static void dobrarValor(int valor) {
        valor = valor * 2;
        System.out.println("Dentro do metodo, valor dobrado: " + valor);
    }
}
