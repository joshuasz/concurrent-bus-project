
package Clases;
   
import static java.lang.Thread.sleep;
import java.util.Random;
import javax.swing.ImageIcon;


public class Imagen4 extends Thread{
    boolean activo = true;
    Random img = new Random();
    Random tiem = new Random();
    int i = 0;
    int tiempo = 0;
    int c = 0;
    

    public void run(){
        i=1;
        while(activo == true){
            tiempo = tiem.nextInt(1400);
            if(i==1){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));
                
                Interfaz1.cuatro.setLocation(550,100);
                i++;
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                c ++;
            }
            if(i==2){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(550,200);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;
            }
            if(i==3){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));               
                Interfaz1.cuatro.setLocation(550,300);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;
            }
            if(i==4){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));                
                Interfaz1.cuatro.setLocation(550,350);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;
            }
            if(i==5){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));             
                Interfaz1.cuatro.setLocation(650,300);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;
            }
            if(i==6){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));             
                Interfaz1.cuatro.setLocation(700,300);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;
            }
            if(i==7){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));                
                Interfaz1.cuatro.setLocation(750,300);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==8){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));               
                Interfaz1.cuatro.setLocation(800,300);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==9){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));               
                Interfaz1.cuatro.setLocation(850,350);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==10){ // esquina guadalupe
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));               
                Interfaz1.cuatro.setLocation(900,300);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==11){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));                
                Interfaz1.cuatro.setLocation(900,350);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==12){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(950,350);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==13){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(950,450);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==14){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(850,450);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==15){ // esquina san pedro
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(850,550);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==16){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(850,600);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==17){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(850,700);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==18){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(850,800);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==19){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(700,810);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;
            if(i==20){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(650,810);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            } 
            if(i==21){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(500,810);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==22){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(450,810);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==23){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(400,810);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==24){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(350,810); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==25){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(300,810);
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==26){ // esquina alajuelita
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(250,810); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==27){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(250,710); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==28){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(250,710); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;              
            }
             if(i==29){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(250,710); // (y,x)        
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;             
            }
             if(i==30){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(150,710); // (y,x) // super lian para 2
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;   
    
            }
             if(i==31){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(150,625); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;
                                               
            }
             if(i==32){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(250,625); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;

                                
            }
             if(i==33){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(350,625); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;

            }
             if(i==34){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(350,525); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;
                
            }
             if(i==35){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(250,425); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++; 
                
            }
             if(i==36){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(425,425); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            if(i==37){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(425,325); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i++;
                c ++;                
            }
            
            if(i==38){
                Interfaz1.cuatro.setIcon(new ImageIcon(Interfaz1.img4));              
                Interfaz1.cuatro.setLocation(550,325); // (y,x)
                try{
                sleep(tiempo);
                } catch (InterruptedException e){ }
                i=1;
                c ++; 
                
            }
                                   
            
            }
        }
    }
}

