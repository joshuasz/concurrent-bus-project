
package Clases;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;



public class Interfaz1 extends JFrame{
    
    //Llama a los botones para el JFrame en conjunto con las imagenes del proyecto
    JButton cliente = new JButton("Cliente");
    JButton iniciar = new JButton("Iniciar");
    JButton detenerTodo = new JButton("Detener Todo");
    public static String img0= "Mapa.png", img1= "1.png", img2 = "2.png", img3 = "3.png",
            img4 = "4.png",img5 = "5.png", img6 = "6.png",img7 = "7.png",
            img8 = "8.png",img9 = "9.png", img10 = "10.png";
    
    //Se definen las variables con los Labels
    public static JLabel cero = new JLabel();
    public static JLabel uno = new JLabel();
    public static JLabel dos = new JLabel();
    public static JLabel tres = new JLabel();
    public static JLabel cuatro = new JLabel();
    public static JLabel cinco = new JLabel();
    public static JLabel seis = new JLabel();
    public static JLabel siete = new JLabel();
    public static JLabel ocho = new JLabel();
    public static JLabel nueve = new JLabel();
    public static JLabel diez = new JLabel();
    //Se definen las imagenes
    JPanel controles = new JPanel();
    JPanel imagenes = new JPanel();
    
    //Se definen los hilos en base a las imagenes
    Imagen1 hilo1 = new Imagen1();
    Imagen2 hilo2 = new Imagen2();
    Imagen3 hilo3 = new Imagen3();
    Imagen4 hilo4= new Imagen4();
    Imagen5 hilo5= new Imagen5();
    Imagen6 hilo6= new Imagen6();
    Imagen7 hilo7= new Imagen7();
    Imagen8 hilo8= new Imagen8();
    Imagen9 hilo9= new Imagen9();
    Imagen10 hilo10= new Imagen10();
    
    int z = 0;
    
    public Interfaz1(){
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        //Se configura las imagenes con los iconos
        cero.setIcon(new ImageIcon(img0));
        uno.setIcon(new ImageIcon(img1));
        dos.setIcon(new ImageIcon(img2));
        tres.setIcon(new ImageIcon(img3));
        cuatro.setIcon(new ImageIcon(img4));
        cinco.setIcon(new ImageIcon(img5));
        seis.setIcon(new ImageIcon(img6));
        siete.setIcon(new ImageIcon(img7));
        ocho.setIcon(new ImageIcon(img8));
        nueve.setIcon(new ImageIcon(img9));
        diez.setIcon(new ImageIcon(img10));
        
        imagenes.setLayout(new FlowLayout());
        //Se agregan las imagenes
        imagenes.add(uno);
        imagenes.add(dos);
        imagenes.add(tres);
        imagenes.add(cuatro);
        imagenes.add(cinco);
        imagenes.add(seis);
        imagenes.add(siete);
        imagenes.add(ocho);
        imagenes.add(nueve);
        imagenes.add(diez);
        //Se configuran los botones
        controles.setLayout(new GridLayout(2, 3));
        controles.add(iniciar);
        controles.add(detenerTodo);
        controles.add(cliente);
        imagenes.add(cero);
        
        add("Center", imagenes);
        add("South", controles);
        
//Controles y se manda a llamar a los hilos
iniciar.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent evt){
        if(hilo1.isAlive() == false){
           if(hilo2.isAlive() == false){
                if(hilo3.isAlive() == false){
                    if(hilo4.isAlive() == false){
                        if(hilo5.isAlive() == false){
                            if(hilo6.isAlive() == false){
                                if(hilo7.isAlive() == false){
                                    if(hilo8.isAlive() == false){
                                        if(hilo9.isAlive() == false){
                                            if(hilo10.isAlive() == false){
                                                  hilo1 = new Imagen1();
                                                  hilo2 = new Imagen2();
                                                  hilo3 = new Imagen3();
                                                  hilo4= new Imagen4();
                                                  hilo5= new Imagen5();
                                                  hilo6= new Imagen6();
                                                  hilo7= new Imagen7();
                                                  hilo8= new Imagen8();
                                                  hilo9= new Imagen9();
                                                  hilo10= new Imagen10();
                                                  hilo1.activo = true;
                                                  hilo2.activo = true;
                                                  hilo3.activo = true;
                                                  hilo4.activo = true;
                                                  hilo5.activo = true;
                                                  hilo6.activo = true;
                                                  hilo7.activo = true;
                                                  hilo8.activo = true;
                                                  hilo9.activo = true;
                                                  hilo10.activo = true;
                                                  hilo1.start();
                                                  hilo2.start();
                                                  hilo3.start();
                                                  hilo4.start();
                                                  hilo5.start();
                                                  hilo6.start();
                                                  hilo7.start();
                                                  hilo8.start();
                                                  hilo9.start();
                                                  hilo10.start();
                                                  z = 1; 
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                                               
                }            
            }   
        } 
    }
}
);

detenerTodo.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent evt){
    if(z==1){
                hilo1.activo = false;
                hilo2.activo = false;
                hilo3.activo = false;
                hilo4.activo = false;
                hilo5.activo = false;
                hilo6.activo = false;
                hilo7.activo = false;
                hilo8.activo = false;
                hilo9.activo = false;
                hilo10.activo = false;
                
                if(hilo1.c == hilo2.c){
                    if(hilo2.c==hilo3.c){
                        if(hilo3.c==hilo4.c){
                            if(hilo4.c==hilo5.c){
                                if(hilo5.c==hilo6.c){
                                    if(hilo6.c==hilo7.c){
                                        if(hilo7.c==hilo8.c){
                                            if(hilo8.c==hilo9.c){
                                                if(hilo9.c==hilo10.c){
                                                    JOptionPane.showMessageDialog(Interfaz1.this, "Destino finalizado");
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                       
                    }
                }
        }        
    }
        });

        cliente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                ClienteInterfaz a = new ClienteInterfaz();
                a.setVisible(true);
            }

        }); 

 

    }
    
    
}
