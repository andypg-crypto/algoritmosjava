
package com.mycompany.datosnumericos;

import javax.swing.JOptionPane;


public class Datosnumericos {

    public static void main(String[] args) {
        
       int entero;
       double decimal;
        
    entero = Integer.parseInt(JOptionPane.showInputDialog("escriba un numero entero"));
    decimal = Double.parseDouble(JOptionPane.showInputDialog("escriba un numero decimal"));  

    
    JOptionPane.showMessageDialog(null, "el # entero es: " + entero);
    JOptionPane.showMessageDialog(null, "el # entero es: " + decimal);
    
    
    }
}
