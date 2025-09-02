
package com.mycompany.parimpar;

import javax.swing.JOptionPane;


public class Parimpar {

    public static void main(String[] args) {
        int num;
        num = Integer.parseInt(JOptionPane.showInputDialog(" escriba un numero "));
        
         if (num % 2 == 0){
             JOptionPane.showInputDialog(null,num + " es par");
             
         }else{
             JOptionPane.showInputDialog(null,num + " es impar");
         }
               
    }
}
    