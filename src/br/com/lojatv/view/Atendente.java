package br.com.lojatv.view;

import br.com.lojatv.model.Tv;
import java.util.Scanner;
public class Atendente {
	Scanner input;
	
	public Atendente() {
		input = new Scanner(System.in);
	}
	
	public int menuPrincipal() {
		System.out.println("Menu Principal");
		System.out.println("1 - Cadastrar TV");
		System.out.println("2 - Listar TV's");
		System.out.println("3 - Remover TV");
		System.out.println("4 - Buscar TV");
		System.out.println("0 - Sair");
		
		int opcao = input.nextInt();
		return opcao;
		
	}
	
	public String tvMarca() {
		System.out.println("Insira a marca da TV:");
		String marca = input.nextLine();
		return marca;
		
	}
	
	public double tvTamanho() {
		System.out.println("Insira o tamanho da TV:");
		double tamanho = input.nextDouble();
		return tamanho;
	}
	
	public String tvResolucao() {
		System.out.println("Insira a resolução da TV:");
		String resolucao = input.nextLine();
		return resolucao;
	}
	
	public double tvPreco() {
		System.out.println("Insira o preço da TV:");
		double preco = input.nextDouble();
		return preco;
	}
	
	public String tvModelo() {
		System.out.println("Insira o modelo da TV:");
		String modelo = input.nextLine();
		return modelo;
	}
	
	public void vizualizarTv(Tv tv) {
		System.out.println("Marca: " + tv.getMarca());
		System.out.println("Tamanho: " + tv.getTamanho());
		System.out.println("Resolução: " + tv.getResolucao());
		System.out.println("Preço: " + tv.getPreco());
		
	}
	
	public String removerTv() {
		System.out.println("Insira o modelo da TV:");
		return input.nextLine();
	}
	
	public void verTvRemovida(String modelo) {
		System.out.println("A TV " + modelo + " foi removida.");
		
	}
	
	public void tvNaoEncontrada() {
		System.out.println("TV não encontrada.");
	}
	
	public String buscarTv() {
		System.out.println("Insira o modelo da TV:");
		return input.nextLine();
	}

	public void finalizarApp() {
		System.out.println("Sistema encerrado.");
	}
	}


