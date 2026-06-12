package retro_ritmo;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Notas {
    private double x = 0;
    private double y = 23;
    private long tiempo = 0;
    BufferedImage imagen;

    public Notas(Juego juego, double x, double y, long tiempo){
        this.x = x;
        this.y = 23;
        this.tiempo = tiempo;

        if (this.x == 181) {
            if(Ventana.Estado == Ventana.ESTADO.JUEGO || Ventana.Estado == Ventana.ESTADO.CARGAR) {
                this.imagen = juego.obtenerImagen(1, 2, 192, 64);
            }else{
                this.imagen = juego.obtenerImagen2(1, 2, 192, 64);
                this.y = 70;
            }
        } else if (this.x == 341) {
            if(Ventana.Estado == Ventana.ESTADO.JUEGO || Ventana.Estado == Ventana.ESTADO.CARGAR) {
                this.imagen = juego.obtenerImagen(2, 2, 192, 64);
            }else{
                this.imagen = juego.obtenerImagen2(2, 2, 192, 64);
                this.y = 70;
            }
        } else if (this.x == 503) {
            if(Ventana.Estado == Ventana.ESTADO.JUEGO || Ventana.Estado == Ventana.ESTADO.CARGAR) {
                this.imagen = juego.obtenerImagen(3, 2, 192, 64);
            }else{
                this.imagen = juego.obtenerImagen2(3, 2, 192, 64);
                this.y = 70;
            }
        } else if (this.x == 664) {
            if(Ventana.Estado == Ventana.ESTADO.JUEGO || Ventana.Estado == Ventana.ESTADO.CARGAR) {
                this.imagen = juego.obtenerImagen(4, 2, 192, 64);
            }else{
                this.imagen = juego.obtenerImagen2(4, 2, 192, 64);
                this.y = 70;
            }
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

        g.drawImage(bufferedImage, (int) x, (int) y, null);

    }

    public double getY(){return this.y;}
    public void setY(double y){this.y = y;}
    public double getX(){return this.x;}
    public void setX(double x){this.x = x;}
    public long getTiempo(){return this.tiempo;}
    public void setTiempo(long tiempo){this.tiempo = tiempo;}
}
