/*
 * Exercicio de Recursividade, inversão de caracteres
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package controller;

public class InverteStringController {

	public InverteStringController() {
		super();
	}

	public String inverter(String texto) {
		// Condição de parada: se o texto estiver vazio ou tiver só 1 letra, 
		// não há o que inverter. Retornamos ele mesmo.
		if (texto.length() <= 1) {
			return texto;
		}
		
		// Fatia 1: Pegamos apenas a primeira letra (da posição 0 até a 1, sem incluir a 1)
		String primeiraLetra = texto.substring(0, 1);
		
		// Fatia 2: Pegamos o resto da palavra (da posição 1 até o final)
		String restoDaPalavra = texto.substring(1);
		
		// Passo recursivo: chamamos a inversão para o resto e somamos a primeira letra no final
		return inverter(restoDaPalavra) + primeiraLetra;
	}
}