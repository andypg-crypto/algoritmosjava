
package com.mycompany.restaurante;

import javax.swing.JOptionPane;


public class Restaurante {

    public static void main(String[] args) {
        
        int mcomida, pc = 0, pb = 0, mbebida, total;
        String mc = "", mb = "";
        
        
        mcomida = Integer.parseInt(JOptionPane.showInputDialog(" restaurante el aprendiz \n"
        + " menu comida \n "
        + " 1. arroz con pollo sopa consome de pollo $ 12000 \n"
        + " 2. arroz con blanco con sancocho de carne $ 15000 \n"
        + " 3. arroz con zanahoria sancocho de gallina $ 17000 \n" 
        + " 4. arroz blanco con sancocho y pechuga a la plancha $ 12000 \n" 
        + " 5. arroz con pollo asado e higado sudado $ 12000 \n"));
        
        switch (mcomida){
            case 1: 
               mc = " arroz con pollo sopa consome de pollo $ 12000 ";
               pc = 12000;
               break;
            case 2:
                mc = " arroz con blanco con sancocho de carne $ 15000 ";
                pc = 15000;
                break;
            case 3:
                mc = " arroz con zanahoria sancocho de gallina $ 17000 ";
                pc = 17000;
                break;
            case 4:
                mc = " arroz blanco con sancocho y pechuga a la plancha $ 12000 ";
                pc = 12000;
                break;  
            case 5:
                mc = " arroz con pollo asado e higado sudado $ 12000 ";
                pc = 12000;
                break;
               
                
              default:
                 JOptionPane.showMessageDialog(null, "la opcion digitada no esta en el menu de comida");    
            }  
                mbebida = Integer.parseInt(JOptionPane.showInputDialog(" menu bebida \n"
                + " 1. agua botella $ 2000 \n" 
                + " 2. jugo natural en agua $ 3000 \n"
	        + " 3. jugo natural en leche $ 4000 \n"
	        + " 4. cerveza $ 4000 \n" 
	        + " 5. ninguna $ 0 \n")); 
          
            switch (mbebida){
               case 1: 
                mb = " agua botella $ 2000 ";
                pb = 2000;
                break;
                case 2:
                mb = " jugo natural en agua $ 3000 ";
                pb = 3000;
                break;
                case 3:
                mb = " jugo natural en leche $ 4000 ";
                pb = 4000;
                break;
                case 4:
                mb = " cerveza $ 4000 ";
                pb = 4000;
                break;  
                case 5:
                mb = " ninguna $ 0 ";
                pb = 0 ;
                break;
                
                default:
                JOptionPane.showMessageDialog(null, "la opcion digitada no esta en el menu de comida");
            }   
                total = pc + pb;
                
              JOptionPane.showMessageDialog(null," comida: " + mc + "\n"
               + " valor:  " + pc + "\n"
               + " bebida: " + mb + "\n"
               + " valor:  " + pb + "\n"
               + " total:  " + total);
    }
            
            
            
}   
    
        