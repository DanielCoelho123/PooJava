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

        // Exercicio 12
        Carro meuCarro = new Carro("Fiat", "Uno", 2010, 30000.0);
        System.out.println("Preco antes do desconto: R$ " + meuCarro.getPreco());
        aplicarDesconto(meuCarro, 10); // 10% de desconto
        System.out.println("Preco apos desconto (objeto alterado via referencia): R$ " + meuCarro.getPreco());

        // Exercicio 13: stack e heap — variavel na stack aponta para objeto no heap
        Carro a = new Carro("VW", "Gol", 2018, 55000.0); // 'a' na stack, objeto no heap
        Carro b = a; // 'b' aponta para o MESMO objeto no heap
        b.setPreco(60000.0);
        System.out.println("Preco via 'a' (mesmo objeto que 'b'): R$ " + a.getPreco()); // 60000

        Carro c = null; // referencia nula — nao aponta para nenhum objeto no heap
        System.out.println("Referencia nula: " + c);
        if (c == null) {
            System.out.println("'c' e null — nao ha objeto no heap para este ponteiro");
        }

        // Exercicio 14: Cliente com 3 construtores
        Cliente cli1 = new Cliente();
        Cliente cli2 = new Cliente("Ana Lima", "123.456.789-00");
        Cliente cli3 = new Cliente("Bruno Silva", "987.654.321-00", "(11) 99999-8888");

        cli1.exibir(); System.out.println("---");
        cli2.exibir(); System.out.println("---");
        cli3.exibir();
    }

    static void dobrarValor(int valor) {
        valor = valor * 2;
        System.out.println("Dentro do metodo, valor dobrado: " + valor);
    }

    // Exercicio 12: objetos sao passados por referencia (heap)
    static void aplicarDesconto(Carro carro, double percentual) {
        double novoPreco = carro.getPreco() * (1 - percentual / 100);
        carro.setPreco(novoPreco);
    }
}
