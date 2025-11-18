package br.com.lojatv.model;

public class Tv {

	private String marca;
	private double tamanho;
	private String resolucao;
	private double preco;
	private String modelo;
	
	public Tv() {
		
		this.marca = "";
		this.modelo = "";
		this.tamanho = 0.0;
		this.resolucao = "";
		this.preco = 0.0;
	}
	
	public Tv(String marca, String modelo, double tamanho, String resolucao, double preco) {
		
		this.marca = marca;
		this.modelo = modelo;
		this.tamanho = tamanho;
		this.resolucao = resolucao;
		this.preco = preco;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}
	
	public String getModelo() {
		return modelo;
	}
	
	public void setModelo() {
		this.modelo = modelo;
	}

	public double getTamanho() {
		return tamanho;
	}

	public void setTamanho(double tamanho) {
		this.tamanho = tamanho;
	}

	public String getResolucao() {
		return resolucao;
	}

	public void setResolucao(String resolucao) {
		this.resolucao = resolucao;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}
	
	
	

	}


