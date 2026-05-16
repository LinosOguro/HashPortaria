package controller;

import br.elinos.ListaGenerica.Lista;
import model.Morador;

public class Portaria {

	Lista[] tabelaHashMoradores;
	
	public Portaria() {
		super();
		tabelaHashMoradores = new Lista[10];
		inicializarTabelaHash();
	}

	private void inicializarTabelaHash() {
		int tamanho = tabelaHashMoradores.length;
		for (int i = 0; i < tamanho; i++) {
			tabelaHashMoradores[i] = new Lista();
		}
	}
	
	public void adicionarMorador(Morador morador) {
		int posicao = morador.hashCode();
		tabelaHashMoradores[posicao].addFirst(morador);
	}
	
	public Morador buscaMorador(Morador morador) throws Exception {
		int posicao = morador.hashCode();
		int tamanho = tabelaHashMoradores[posicao].size();
		for (int i = 0; i < tamanho; i++) {
			Morador m = (Morador) tabelaHashMoradores[posicao].get(i);
			if (m.apartamento == morador.apartamento) {
				morador.nome = m.nome;
				morador.modeloCarro = m.modeloCarro;
				morador.corCarro = m.corCarro;
				morador.placa = m.placa;
				break;
			}
		}
		if (morador.nome == null) {
			throw new Exception("Morador não encontrado");
		}
		return morador;
	}
	
	public void removerMorador(Morador morador) throws Exception {
		int posicao = morador.hashCode();
		int tamanho = tabelaHashMoradores[posicao].size();
		for (int i = 0; i < tamanho; i++) {
			Morador m = (Morador) tabelaHashMoradores[posicao].get(i);
			if (m.apartamento == morador.apartamento) {
				tabelaHashMoradores[posicao].remove(i);
				break;
			}
		}
	}
	
	public void listarAndar(int andar) throws Exception {
		int posicao = hashAndar(andar);
		int tamanho = tabelaHashMoradores[posicao].size();
		for (int i = 0; i < tamanho; i++) {
			Morador m = (Morador) tabelaHashMoradores[posicao].get(i);
			System.out.println(m.toString());
		}
	}
	
	private int hashAndar(int andar) {
		return andar - 1;
	}
}
