/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula2.exemplo1.pkgif;

import javax.swing.JOptionPane;

/**
 *
 * @author jwern
 */
public class Aula2Exemplo1If {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
            double numero,metade;
            numero = Double.parseDouble(JOptionPane.showInputDialog("Insira um número: "));

            if ( numero > 10 ) {
            metade = numero / 2;
            JOptionPane.showMessageDialog(null,"A metade é: " + metade);
           }

    }
    
}
