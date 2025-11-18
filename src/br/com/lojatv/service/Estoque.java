package br.com.lojatv.service;

import br.com.lojatv.view.Atendente;
import br.com.lojatv.model.Tv;
import java.util.List;
import java.util.ArrayList;

public class Estoque {
	List<Tv> listaTv;
	
	public Estoque() {
		
		listaTv = new ArrayList<>();
	}
	
	public void gerenciarEstoque(int opcao, Atendente atendente) {
		
		switch(opcao) {
		
		case 0 ->{
			atendente.finalizarApp();
		}
		
		case 1 -> {
			String marca = atendente.tvMarca();
			String modelo = atendente.tvModelo();
			double tamanho = atendente.tvTamanho();
			String resolucao = atendente.tvResolucao();
			double preco = atendente.tvPreco();
			
			Tv tv = new Tv(marca, modelo, tamanho, resolucao, preco);
			listaTv.add(tv);
			
		}
		
		case 2 -> {
			for(Tv tv : listaTv) {
				
				atendente.vizualizarTv(tv);
				
			}
		}
		
		case 3 -> {
			String modelo = atendente.removerTv();
			boolean removido = false;
			
			for (int indice = 0; indice < listaTv.size(); indice++) {
				if(listaTv.get(indice).getModelo().equalsIgnoreCase(modelo)) {
					listaTv.remove(indice);
					removido = true;
					break;
				}
				
				if(removido) {
					atendente.verTvRemovida(modelo);
				}
				
				else {
					atendente.tvNaoEncontrada();
				}
			}
			
		}
		
		case 4 -> {
			String modelo = atendente.buscarTv();
			
			for (int indice = 0; indice < listaTv.size(); indice ++) {
				if(listaTv.get(indice).getModelo().equalsIgnoreCase(modelo)) {
					atendente.vizualizarTv(listaTv.get(indice));
				}
			}
		}
		
		
		}
		
		
	}



	}


