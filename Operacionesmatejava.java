
package com.mycompany.operacionesmate;

import javax.swing.JOptionPane;


public class Operacionesmate {

    public static void main(String[] args) {
        int n1, n2, suma, rest, mult;
        double divi;
        
        n1 = Integer.parseInt(JOptionPane.showInputDialog("escriba un numero entero"));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("escriba otro numero entero"));
        
        suma = n1 + n2;
        rest = n1 - n2;
        mult = n1 * n2;
        divi = n1 / n2;
        
        JOptionPane.showMessageDialog(null,"la suma es: " + suma);
        JOptionPane.showMessageDialog(null,"la resta es: " + rest);
        JOptionPane.showMessageDialog(null,"la multiplicacion es: " + mult);
        JOptionPane.showMessageDialog(null,"la division es: " + divi);
          
        
    }
}