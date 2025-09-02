
package com.mycompany.promedio;

import javax.swing.JOptionPane;


public class Promedio {

    public static void main(String[] args) {
       int nota1, nota2, nota3, suma;
       double promedio;
       String aprendiz;
       
       aprendiz = JOptionPane.showInputDialog("escriba su nombre");
       nota1 = Integer.parseInt(JOptionPane.showInputDialog("escriba nota 1"));
       nota2 = Integer.parseInt(JOptionPane.showInputDialog("escriba nota 2"));
       nota3 = Integer.parseInt(JOptionPane.showInputDialog("escriba nota 3"));
       
       suma = nota1 + nota2 + nota3;
       promedio = suma / 3;
       
       JOptionPane.showMessageDialog(null,"su promedio de nota señor(@)" + aprendiz + " es "+ promedio);
       
    }

}
