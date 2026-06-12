package retro_ritmo;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Cuerda {
    private double x = 200;
    private double y = 45;
    BufferedImage imagen;

    public Cuerda(Juego juego){
        this.x = 200;
        this.y = 45;
        if(Ventana.Estado == Ventana.ESTADO.JUEGO || Ventana.Estado == Ventana.ESTADO.CARGAR) {
            this.imagen = juego.getCuerda();
        }else{
            this.imagen = juego.getCuerdaMulti();
            this.y = 100;
            this.x = 32;
        }
    }

    public void tick(){
        y+=1.5;
    }

    public void tickMulti() { y+=1; }

    public void dibujar(Graphics g){
        BufferedImage bufferedImage = new BufferedImage(imagen.getWidth(), imagen.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D bufferedGraphics = bufferedImage.createGraphics();
        bufferedGraphics.drawImage(imagen, 0, 0, null);
        bufferedGraphics.dispose();

        g.drawImage(bufferedImage, (int)x, (int)y, null);
    }

    public double getY(){return this.y;}
    public void setY(double y){this.y = y;}
}