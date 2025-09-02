
package com.mycompany.menufrutas;

import javax.swing.JOptionPane;


public class Menufrutas {

    public static void main(String[] args) {
        int fruta, fll, valorf, valortf;
        
        fruta = Integer.parseInt(JOptionPane.showInputDialog(" dispendio de frutas \n"
        + " 1. para manzana $ 2000 \n "
        + " 2. para peras $ 2500 \n " 
        + " 3. para piñas $ 3000 \n " 
        + " 4. para lulo $ 2000 \n"
        + " 5. para fresa $ 4000 \n")); 
        
        switch (fruta){
            case 1: 
                valorf = 2000;
                fll = Integer.parseInt(JOptionPane.showInputDialog(" cuantas frutas va a llevar? " ));
                valortf = valorf * fll;
                JOptionPane.showMessageDialog(null," fruta escogida manzana \n"
                + "cantidad: " + fll + "\n"
                + " valor unitario: " + valorf + "\n"
                + " total a pagar: " + valortf + "\n");
                break;
                
            case 2: 
                valorf = 2500;
                fll = Integer.parseInt(JOptionPane.showInputDialog(" cuantas frutas va a llevar? " ));
                valortf = valorf * fll;
                JOptionPane.showMessageDialog(null," fruta escogida pera \n"
                + "cantidad: " + fll + "\n"
                + " valor unitario: " + valorf + "\n"
                + " total a pagar: " + valortf + "\n");
                break;
                
            case 3: 
                valorf = 3000;
                fll = Integer.parseInt(JOptionPane.showInputDialog(" cuantas frutas va a llevar? " ));
                valortf = valorf * fll;
                JOptionPane.showMessageDialog(null," fruta escogida piña \n"
                + "cantidad: " + fll + "\n"
                + " valor unitario: " + valorf + "\n"
                + " total a pagar: " + valortf + "\n");
                break;
                
            case 4: 
                valorf = 2000;
                fll = Integer.parseInt(JOptionPane.showInputDialog(" cuantas frutas va a llevar? " ));
                valortf = valorf * fll;
                JOptionPane.showMessageDialog(null," fruta escogida lulo \n"
                + "cantidad: " + fll + "\n"
                + " valor unitario: " + valorf + "\n"
                + " total a pagar: " + valortf + "\n");
                break;
                
            case 5: 
                valorf = 4000;
                fll = Integer.parseInt(JOptionPane.showInputDialog(" cuantas frutas va a llevar? " ));
                valortf = valorf * fll;
                JOptionPane.showMessageDialog(null," fruta escogida fresa \n"
                + "cantidad: " + fll + "\n"
                + " valor unitario: " + valorf + "\n"
                + " total a pagar: " + valortf + "\n");
                break;
            default:
                JOptionPane.showMessageDialog(null," no esta dentro de las opciones e fruta ");
                
                
           
                
           
                
            
                    
                
        }
        
                
              
        
    }
}
