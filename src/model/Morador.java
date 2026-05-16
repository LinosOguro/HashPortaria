package model;

import java.util.Objects;

public class Morador {

	public int apartamento;
	public String nome;
	public String modeloCarro;
	public String corCarro;
	public String placa;
	
	@Override
	public String toString() {
		return "\nMorador \nApartamento=" + apartamento 
				+ "\nNome=" + nome 
				+ "\nModelo do Carro=" + modeloCarro 
				+ "\nCor do Carro="	+ corCarro 
				+ "\nPlaca=" + placa;
	}

	@Override
	public int hashCode() {
		int andar = apartamento / 100;
		return andar - 1;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Morador other = (Morador) obj;
		return apartamento == other.apartamento && Objects.equals(corCarro, other.corCarro)
				&& Objects.equals(modeloCarro, other.modeloCarro) && Objects.equals(nome, other.nome)
				&& Objects.equals(placa, other.placa);
	}
	
	
}
