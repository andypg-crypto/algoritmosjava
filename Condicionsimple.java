
package com.mycompany.condicionsimple;

import javax.swing.JOptionPane;

public class Condicionsimple {

    public static void main(String[] args) {
        int num;
        
        num = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero entero"));
        if (num > 0){
            JOptionPane.showMessageDialog(null, num + " es positivo " );
        }
        else {
            JOptionPane.showMessageDialog(null, num + " es negativo " );
        }
    }
}
