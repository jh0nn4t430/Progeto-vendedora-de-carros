package com.lennonproject.compraevendacarros;

public class Vendedor {
	
	
	
	    private String nome;
	    private int quantidadeVendas;
	    private double totalVendas;

	    // Comissão de 5%
	    private final double TAXA_COMISSAO = 0.05;

	    public Vendedor(String nome) {
	        this.nome = nome;
	        this.quantidadeVendas = 0;
	        this.totalVendas = 0;
	    }

	    // Registrar venda
	    public void registrarVenda(double valorVenda) {
	        quantidadeVendas++;
	        totalVendas += valorVenda;
	    }

	    // Calcular comissão
	    public double calcularComissao() {
	        return totalVendas * TAXA_COMISSAO;
	    }

	    // Retornar relatório
	    public String gerarRelatorio() {

	        return "===== RELATÓRIO DO VENDEDOR ====="
	                + "\nNome: " + nome
	                + "\nQuantidade de vendas: " + quantidadeVendas
	                + "\nTotal vendido: R$ " + totalVendas
	                + "\nComissão (5%): R$ " + calcularComissao();
	    }

		public String getNome() {
			
			return null;
		}
	}


