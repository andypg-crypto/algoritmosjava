
package com.mycompany.ciclomientras;

import javax.swing.JOptionPane;

public class Ciclomientras {

    public static void main(String[] args) {
        int a = 1;
        
        while (a <= 12) {            
            JOptionPane.showMessageDialog(null, " 3 * " + a + " = " + (3 * a));
            a = a + 1;
        }
    }
}
