
package com.mycompany.segunswitch;

import javax.swing.JOptionPane;


public class Segunswitch {

    public static void main(String[] args) {
       int color;
       color = Integer.parseInt(JOptionPane.showInputDialog(" escoja un color \n"
       + " 1 para amarillo \n"
       + " 2 para azul \n"
       + " 3 para rojo \n"
       + " 4 para verde \n"
       + " 5 para negro \n"));
       
       switch (color){
           case 1:
               JOptionPane.showMessageDialog(null, " color escogido amarillo " );
               break;
               case 2:
               JOptionPane.showMessageDialog(null, " color escogido azul " );
               break;
               case 3:
               JOptionPane.showMessageDialog(null, " color escogido rojo " );  
               break;
               case 4:
               JOptionPane.showMessageDialog(null, " color escogido verde " );
               break;
               case 5:
               JOptionPane.showMessageDialog(null, " color escogido negro" );  
               break;
               
               default:
                   JOptionPane.showMessageDialog(null," el color no esta dentro de las opciones " );
                     
               
       }        
       
    }
}
