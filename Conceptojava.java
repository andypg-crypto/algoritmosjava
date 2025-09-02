

package com.mycompany.concepti;

import javax.swing.JOptionPane;


public class Concepto {

    public static void main(String[] args) {
        
        String nombre;
        int edad;
        double num;
                
        nombre = JOptionPane.showInputDialog("escriba su nombre: ");
        edad = Integer.parseInt(JOptionPane.showInputDialog("escriba su edad: "));
        num = Double.parseDouble(JOptionPane.showInputDialog("escriba un numero decimal: "));
        
        JOptionPane.showMessageDialog(null, "su nombre es: "+ nombre);
        JOptionPane.showMessageDialog(null, "su edad es: " + edad);
        JOptionPane.showMessageDialog(null, "# decimal es: " + num);
        
       
        
        
            
         
        
    }
}
