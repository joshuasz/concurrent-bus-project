
package Clases;

import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Interfaz extends JPanel{
    @Override
    public void paint(Graphics g){
        //Se manda a llamar la imagen del proyecto
        Dimension dimension = this.getSize();
        ImageIcon icon = new ImageIcon(getClass().getResource("Mapa.png"));
        Interfaz1 ventana = new Interfaz1();
        ventana.setLocationRelativeTo(null);
        setOpaque(false);
        super.paintChildren(g);

   
    }
}
