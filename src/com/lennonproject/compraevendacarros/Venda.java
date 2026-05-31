package com.lennonproject.compraevendacarros;

import java.time.LocalDate;

public class Venda {

    private String marca;
    private String modelo;
    private double preco;

    private Cliente cliente;
    private Vendedor vendedor;

    private LocalDate dataVenda;

    public Venda(String marca, String modelo, double preco,
                 Cliente cliente, Vendedor vendedor) {

        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
        this.cliente = cliente;
        this.vendedor = vendedor;

        this.dataVenda = LocalDate.now();
    }

    public double getPreco() {
        return preco;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public String exibirVenda() {

        return "===== DADOS DA VENDA ====="
                + "\nCarro: " + marca + " " + modelo
                + "\nPreço: R$ " + preco
                + "\nData: " + dataVenda
                + "\nCliente: " + cliente.getNome()
                + "\nVendedor: " + vendedor.getNome();
    }
}