package Main;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        String frase = JOptionPane.showInputDialog("digite uma frase");
        int vezes = Integer.parseInt(JOptionPane.showInputDialog("quantas vezes voce deseja repetir a frase?"));
        for (int i = 1; i <= vezes; i++) {
            JOptionPane.showMessageDialog(null, frase);
        }
    }
}
