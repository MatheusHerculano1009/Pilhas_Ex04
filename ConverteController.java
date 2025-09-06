//4. Implementar um novo projeto Java com base biblioteca PilhaInt que permita a conversão de
//decimais para binários, a qual se dá dividindo, sucessivamente, o valor de entrada por 2 e
//concatenando os restos da divisão do úl�mo para o primeiro.

//O projeto deve ter uma classe ConverteController no package controller, que inicialize uma pilha
//de inteiros e com um método decToBin(int decimal): String, que, recebendo um número decimal
//e realizando as operações, irá inserindo os restos das divisões na pilha. Ao término do
//empilhamento, deverá ser feita a operação de desempilhar, concatenando cada número
//desempilhado (Convertendo para String) com o próximo, até a pilha esvaziar.
//Deve-se ter também uma classe Principal no package view que permita ao usuário inserir um
//número decimal limitado a 1000.

package controller;

import Pilha_Matheus.Pilha;
import Pilha_Matheus.No;

public class ConverteController {

	public ConverteController() {
		super();
	}
	
	Pilha m = new Pilha();
	
	public void decToBin(int decimal) throws Exception {
		if (decimal != 1) {
			while (decimal > 0) {
					m.Push(decimal % 2);
					decimal = decimal/2;
			}
			System.out.println("EM BINARIO: ");
			while (!m.isEmpty()) {
				System.out.print(+m.Top());
				m.Pop();
			}
		}
		else {
			System.out.print("EM BINÁRIO: 1");
		}
		
	}

}
