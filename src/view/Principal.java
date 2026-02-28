/*
 * Exercicio de Recursividade, inversão de caracteres
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package view;
import controller.InverteStringController;
import javax.swing.JOptionPane;

public class Principal {

	public static void main(String[] args) {
		InverteStringController ctrl = new InverteStringController();
		
		String texto = JOptionPane.showInputDialog("Digite uma palavra ou frase para inverter: ");
		
		// Verifica se o usuário digitou algo e não cancelou a janela
		if (texto != null && !texto.isEmpty()) {
			// Chamando o método recursivo
			String textoInvertido = ctrl.inverter(texto);
			
			JOptionPane.showMessageDialog(null, 
				"Original: " + texto + "\n" +
				"Invertido: " + textoInvertido
			);
		} else {
			JOptionPane.showMessageDialog(null, "Nenhum texto foi digitado.");
		}
	}
}