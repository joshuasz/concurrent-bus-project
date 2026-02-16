

package Clases;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Logger;

public class Rutas {
    
    
    public static void main(String[] args) {
        
        Interfaz1 ventana = new Interfaz1();        
        ventana.setSize(1200,1000);
        ventana.setLocationRelativeTo(null);
        ventana.setTitle("Sistema de buses Cafuller");
        ventana.setVisible(true);
        new clock();
        
        ServerSocket servidor = null;
        Socket sc = null;
        DataInputStream in;
        DataOutputStream out;
        
        final int PUERTO = 8000;
        try{
            servidor = new ServerSocket(PUERTO);
            System.out.println("Server iniciado");
            
          while(true){
              sc = servidor.accept();
              
              System.out.println("Cliente conectado");
              in = new DataInputStream(sc.getInputStream());
              out = new DataOutputStream(sc.getOutputStream());
              
              String start =in.readUTF();
              //Indica la conxeion del servidor con el cliente
              
              System.out.println(start);
              out.writeUTF("Servidor Cafuller Conectado");
              
              String msm =in.readUTF();
              
              System.out.println(msm);
              
              //Primer Bus
              out.writeUTF(Interfaz1.uno.getLocation().toString());
              
              //Segundo Bus
              String b2 = in.readUTF();
              
              System.out.println(b2);
              out.writeUTF(Interfaz1.dos.getLocation().toString());
              
              //Tercer Bus
              String b3 = in.readUTF();
              
              System.out.println(b3);
              out.writeUTF(Interfaz1.tres.getLocation().toString());
              
              //Cuarto Bus
              String b4 = in.readUTF();
              
              System.out.println(b4);
              out.writeUTF(Interfaz1.cuatro.getLocation().toString());
              
              //Quinto Bus
              String b5 = in.readUTF();
              
              System.out.println(b5);
              out.writeUTF(Interfaz1.cinco.getLocation().toString());
              
              //Sexto Bus
              String b6 = in.readUTF();
              
              System.out.println(b6);
              out.writeUTF(Interfaz1.seis.getLocation().toString());
              
              //Septimo Bus
              String b7 = in.readUTF();
              
              System.out.println(b7);
              out.writeUTF(Interfaz1.siete.getLocation().toString());
              
              //Octavo bus
              String b8 = in.readUTF();
              
              System.out.println(b8);
              out.writeUTF(Interfaz1.ocho.getLocation().toString());
              
              //Noveno bus
              String b9 = in.readUTF();
              
              System.out.println(b9);
              out.writeUTF(Interfaz1.nueve.getLocation().toString());
              
              //Decimo bus
              String b10 = in.readUTF();
              
              System.out.println(b10);
              out.writeUTF(Interfaz1.diez.getLocation().toString());
              
              //Cerramos el socket
              //Se desconecta el cliente del servidor
              sc.close();
              System.out.println("Cliente Cafuller ha sido desconectado.");
              
          
          }
        
        }catch(Exception e){
            Logger.getLogger(Rutas.class.getName());
        }       

    }   
}
