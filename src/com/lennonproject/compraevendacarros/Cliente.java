package com.lennonproject.compraevendacarros;

public class Cliente {
	

	    private String nome;
	    private String cpf;
	    private String email;
	    private String telefone;
	    private String endereco;

	    public Cliente(String nome, String cpf, String email,
	                   String telefone, String endereco) {

	        this.nome = nome;
	        this.cpf = cpf;
	        this.email = email;
	        this.telefone = telefone;
	        this.endereco = endereco;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public String exibirDados() {

	        return "===== DADOS DO CLIENTE ====="
	                + "\nNome: " + nome
	                + "\nCPF: " + cpf
	                + "\nE-mail: " + email
	                + "\nTelefone: " + telefone
	                + "\nEndereço: " + endereco;
	    }
	}
	


