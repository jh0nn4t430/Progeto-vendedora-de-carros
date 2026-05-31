package com.lennonproject.compraevendacarros;


import javax.swing.JOptionPane;

public class Empressa {

	public static void main(String[] args) {

	    JOptionPane.showMessageDialog(
	            null,
	            "===== SISTEMA DE VENDAS DE CARROS ====="
	    );

	    // ================= VENDEDOR =================
	    String nomeVendedor = JOptionPane.showInputDialog(
	            "Digite o nome do vendedor:"
	    );

	    Vendedor vendedor = new Vendedor(nomeVendedor);

	    // ================= CLIENTE =================
	    String nomeCliente = JOptionPane.showInputDialog("Nome do cliente:");
	    String cpf = JOptionPane.showInputDialog("CPF:");
	    String email = JOptionPane.showInputDialog("Email:");
	    String telefone = JOptionPane.showInputDialog("Telefone:");
	    String endereco = JOptionPane.showInputDialog("Endereço:");

	    Cliente cliente = new Cliente(nomeCliente, cpf, email, telefone, endereco);

	    // ================= CARRO =================
	    String marca = JOptionPane.showInputDialog("Marca do carro:");
	    String modelo = JOptionPane.showInputDialog("Modelo:");
	    double preco = Double.parseDouble(
	            JOptionPane.showInputDialog("Preço do carro:")
	    );

	    // ================= FATURAMENTO =================
	    FaturamentoDiario faturamento = new FaturamentoDiario();

	    // ================= VENDA =================
	    Venda venda = new Venda(marca, modelo, preco, cliente, vendedor);

	    // registra venda no vendedor
	    vendedor.registrarVenda(venda.getPreco());

	    // registra no faturamento diário
	    faturamento.adicionarVenda(venda.getPreco());

	    // ================= RELATÓRIOS =================
	    JOptionPane.showMessageDialog(
	            null,
	            cliente.exibirDados()
	    );

	    JOptionPane.showMessageDialog(
	            null,
	            venda.exibirVenda()
	    );

	    JOptionPane.showMessageDialog(
	            null,
	            vendedor.gerarRelatorio()
	    );

	    // ================= CONSULTA FATURAMENTO =================
	    faturamento.consultarFaturamento();

	    System.exit(0);
	}}