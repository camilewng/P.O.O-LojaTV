package br.com.lojatv.main;

import br.com.lojatv.service.Estoque;
import br.com.lojatv.view.Atendente;
public class LojaTvApp {

	public static void main(String[] args) {
		
		Atendente atendente = new Atendente();
		Estoque estoque = new Estoque();
		int opcaoMenuEscolhida = 1;
		
		do {
			opcaoMenuEscolhida = atendente.menuPrincipal();
			estoque.gerenciarEstoque(opcaoMenuEscolhida, atendente);
		} while (opcaoMenuEscolhida != 0);
		
		atendente.finalizarApp();
	}
		
		

	}


