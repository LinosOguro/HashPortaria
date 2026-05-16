package view;

import java.util.Scanner;

import controller.Portaria;
import model.Morador;

public class Principal {

	public static void main(String[] args) {
		Portaria p = new Portaria();
		Scanner sc = new Scanner(System.in);

		int opc = 0;
		
		while (opc != 9) {
			System.out.println("===== PORTARIA ====="
							+ "\n1 - Cadastrar Morador"
							+ "\n2 - Buscar Morador"
							+ "\n3 - Remover Morador"
							+ "\n4 - Listar Andar"
							+ "\n9 - Sair");
			
			opc = sc.nextInt();
			sc.nextLine();
			
			try {
				switch (opc) {
				case 1:
					Morador m1 = new Morador();
					System.out.print("Apartamento: ");
					m1.apartamento = sc.nextInt();
					sc.nextLine();
					
					System.out.print("Nome: ");
					m1.nome = sc.nextLine();
					
					System.out.print("Modelo do carro: ");
					m1.modeloCarro = sc.nextLine();
					
					System.out.print("Cor do carro: ");
					m1.corCarro = sc.nextLine();
					
					System.out.print("Placa: ");
					m1.placa = sc.nextLine();
					
					p.adicionarMorador(m1);
					System.out.println("\nMorador cadastrado!\n");
					break;

				case 2:
					Morador mb = new Morador();
					System.out.print("Número do apartamento: ");
					mb.apartamento = sc.nextInt();
					p.buscaMorador(mb);
					System.out.println(mb.toString() + "\n");
					break;

				case 3:
					Morador mr = new Morador();
					System.out.print("Número do apartamento: ");
					mr.apartamento = sc.nextInt();
					p.removerMorador(mr);
					System.out.println("\nMorador removido!\n");
					break;

				case 4:
					System.out.print("Digite o andar: ");
					int andar = sc.nextInt();
					p.listarAndar(andar);
					break;

				case 9:
					System.out.println("Encerrando sistema...");
					break;
					
				default:
					System.out.println("Opção inválida!");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		sc.close();
	}
}
