

package com.mycompany.examen;

import javax.swing.JOptionPane;


public class Examen {

    public static void main(String[] args) {
        
        String nombre, id = null;
	double peso = 0, estatura = 0, imc;
	int contador, opcion;
        
        
        contador = 1;
        JOptionPane.showMessageDialog(null,"***** clinica si te salvas ******");
        JOptionPane.showMessageDialog(null,"***********");
         
        JOptionPane.showInputDialog(" ingrese 1 para comenzar o 2 para salir");
        
        while (contador == 1){
            JOptionPane.showInputDialog("ingrese nombre del paciente");
            JOptionPane.showInputDialog("ingrese id del paciente");
            JOptionPane.showInputDialog("ingrese su peso en kilogramos");
            JOptionPane.showInputDialog("ingrese su estatura en metros");
            
            imc = peso / (estatura * estatura);
            
            JOptionPane.showMessageDialog(null,"******************");
            JOptionPane.showMessageDialog(null,"Paciente: " + id + " id: " + id);
            JOptionPane.showMessageDialog(null,"Peso: " + peso + " kg");
            JOptionPane.showMessageDialog(null,"Estatura: " + estatura + " Mt");
            JOptionPane.showMessageDialog(null,"******************");
            
            JOptionPane.showMessageDialog(null,"***************** Resultados *****************");
            JOptionPane.showMessageDialog(null,"IMC: " + imc + " masa muscular");
            
         	
            if (imc < 18.5) {
               JOptionPane.showMessageDialog(null,"Diagnóstico: Clasificación: Peso insuficiente");
            } else {
            if (imc >= 18.5 & imc <= 24.9) {
               JOptionPane.showMessageDialog(null,"Diagnóstico: Clasificación: Peso normal o saludable");
            } else {
            if (imc >= 25.0 & imc <= 29.9) {
               JOptionPane.showMessageDialog(null,"Diagnóstico: Clasificación: Sobrepeso");
            } else {
              JOptionPane.showMessageDialog(null,"Diagnóstico: Clasificación: Obesidad");
            }
        }
 

            JOptionPane.showMessageDialog(null,"************************");

            contador = contador + 1;
            
            JOptionPane.showInputDialog("Ingrese 1 para continuar o 2 para salir:");
            
           JOptionPane.showMessageDialog(null,"Pacientes ingresados en la jornada: " + contador);
        }
                            
            
        }           
    }          
}                    
            
            
        
                
        

