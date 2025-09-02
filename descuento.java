

package facturaiva;

import javax.swing.JOptionPane;


public class descuento{
 
    public static void main(String[] args) {
       
        String nombre, articulo ;
        int valoru, cantidad, subtotal, id, descuento;
        double iva, total, tdescuento;
        
        JOptionPane.showMessageDialog(null," ***tienda no te pases***"
        + " _-_-_-_-_-_-_-_-_-_-_-_-_- ");
        id = Integer.parseInt(JOptionPane.showInputDialog("escriba su id del cliente"));
        nombre = JOptionPane.showInputDialog(null,"escriba su nombre cliente");
        JOptionPane.showMessageDialog(null,"**** articulo ****");
        articulo = JOptionPane.showInputDialog(null,"escriba descripcion del articulo");
        cantidad = Integer.parseInt(JOptionPane.showInputDialog("cantidad del articulo"));
        valoru = Integer.parseInt(JOptionPane.showInputDialog("escriba valor unitario"));
        descuento = Integer.parseInt(JOptionPane.showInputDialog("cuanto es descuento"));
        
        subtotal = valoru * cantidad;
	iva = subtotal * 0.19; // otra forma (subtotal * 19 )/100
        tdescuento = (subtotal * descuento) / 100;
	total = subtotal + iva;
        
        JOptionPane.showMessageDialog(null,"**** descripcion de factura **** "
        + " _-_-_-_-_-_-_-_-_-_-_-_-_- ");
        JOptionPane.showMessageDialog(null," id cliente: " + id + "\n" 
                
        + "cliente: " + nombre + "\n"
        + "articulo: " + articulo + "\n"
        + "cantidad: " + cantidad + "\n"
        + "valor unitario: " + valoru + "\n"
        + "subtotal: $" + subtotal + "\n"
        + "iva: $" + iva + "\n"
        + "descuento del: " + descuento + " % = " + tdescuento + "\n"
        + "total: $" + total + "\n");    
        
    }
}
