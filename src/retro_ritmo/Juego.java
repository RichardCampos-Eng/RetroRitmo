package retro_ritmo;

import javax.imageio.ImageIO;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import javax.sound.sampled.*;

import static com.sun.java.accessibility.util.AWTEventMonitor.addKeyListener;

public class Juego {
    private Ventana ventana;
    private BufferedImage fondo1;  //imagen del menu
    private BufferedImage fondo2;  //imagen del solitario
    private BufferedImage fondo3;  //imagen de pausa
    private BufferedImage fondo4;  //imagen de CARGA
    private BufferedImage fondo5;  //imagen de CARGA pausa
    private BufferedImage fondo6;  //imagen multijuador
    private BufferedImage cuerda;  //imagen de cuerda
    private BufferedImage cuerdaMulti;  //imagen de cuerda multijugador
    private BufferedImage ScoreBoard; //imagen de tablero de puntos
    private BufferedImage Portafolio;  //imagen al presionar tecla 1
    private BufferedImage Portafolio2;
    private Clip[] clips; // Añadimos una variable para el clip de música
    private boolean Spam = false;
    private boolean Spam2 = false;

    public Juego(int ancho, int alto) {
        ventana = new Ventana(ancho,alto);
        cargarFondo();
        cargarMusica(); // Cargar la música aquí
        //cargarMusica("musica_menu.wav");
    }

    public void update() {

    }

    public void render() {
        ventana.render(this);
    }

    public void cargarFondo() {   //imagenes generales
        try {
            fondo1 = ImageIO.read(new File("menu_inicio2.gif"));
            fondo2 = ImageIO.read(new File("menu_inicio.jpg"));
            fondo3 = ImageIO.read(new File("pausa.jpg"));
            fondo4 = ImageIO.read(new File("Editar.jpg"));
            fondo5 = ImageIO.read(new File ("pausaCargar.jpg"));
            fondo6 = ImageIO.read(new File("menu_multijugador.jpg"));
            cuerda = ImageIO.read(new File("Cuerda.png"));
            cuerdaMulti = ImageIO.read(new File("CuerdaMulti.png"));
            ScoreBoard = ImageIO.read(new File("ScoreBoard.png"));
            Portafolio = ImageIO.read(new File("SpriteSheet.png"));
            Portafolio2 = ImageIO.read(new File("SpriteSheetMult.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void cargarMusica() {
        clips = new Clip[4]; // Creamos un arreglo de clips con tamaño 4

        // Cargar cada una de las cuatro canciones
        for (int i = 0; i < 4; i++) {
            String musicLocation = "cancion" + (i + 1) + ".wav";
            try {
                File musicPath = new File(musicLocation);

                if (musicPath.exists()) {
                    AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
                    clips[i] = AudioSystem.getClip();
                    clips[i].open(audioInput);
                } else {
                    System.out.println("No se encontró el archivo de música: " + musicLocation);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void iniciarMusica(int indice) {
        if (indice >= 0 && indice < 4 && clips[indice] != null) {
            clips[indice].start();
            if(Ventana.Adelantar == Ventana.ADELANTAR.Activado){
                if(Spam == false && Spam2 == false){
                    Adelantar(6,clips[indice]); //SALTO DE 6 SEGUNDOS
                    Spam = true;
                }
            }
            if(Ventana.Adelantar == Ventana.ADELANTAR.Desactivado){
                Spam = false;
            }
            if(Ventana.Atrasar == Ventana.ATRASAR.Activado && !Spam && !Spam2){
                if(Spam == false && Spam2 == false) {
                    Atrasar(6, clips[indice]); //SALTO DE 6 SEGUNDOS
                    Spam2 = true;
                }
            }
            if(Ventana.Atrasar == Ventana.ATRASAR.Desactivado){
                Spam2 = false;
            }
        }
    }
    public void Adelantar(int seconds, Clip clip) {
        long currentFrame = clip.getMicrosecondPosition();
        long skipFrames = seconds * 1000000; // converting seconds to microseconds
        long newFramePosition = currentFrame + skipFrames;

        if (newFramePosition < clip.getMicrosecondLength()) {
            clip.setMicrosecondPosition(newFramePosition);
        } else {
            clip.setMicrosecondPosition(clip.getMicrosecondLength());
        }
    }
    public void Atrasar(int seconds, Clip clip) {
        long currentFrame = clip.getMicrosecondPosition();
        long skipFrames = seconds * 1000000; // converting seconds to microseconds
        long newFramePosition = currentFrame - skipFrames;

        if (newFramePosition > 0) {
            clip.setMicrosecondPosition(newFramePosition);
        } else {
            clip.setMicrosecondPosition(0);
        }
    }

    public void detenerMusica(int indice) {
        if (indice >= 0 && indice < 4 && clips[indice] != null && clips[indice].isRunning()) {
            clips[indice].stop();
        }
    }

    public void reiniciarMusica(int indice) {
        if (indice >= 0 && indice < 4 && clips[indice] != null) {
            clips[indice].stop();  // Detenemos la reproducción
            clips[indice].setFramePosition(0);  // Reiniciamos la posición de reproducción
            //clips[indice].start();  // Iniciamos la reproducción desde el principio
        }
    }

    public BufferedImage getFondo1() {
        return fondo1;
    }
    public BufferedImage getFondo2() {
        return fondo2;
    }
    public BufferedImage getFondo3() {
        return fondo3;
    }
    public BufferedImage getFondo4() { return fondo4; }
    public BufferedImage getFondo5() {
        return fondo5;
    }
    public BufferedImage getFondo6() {
        return fondo6;
    }
    public BufferedImage getCuerda() {
        return cuerda;
    }
    public BufferedImage getCuerdaMulti() {
        return cuerdaMulti;
    }
    public BufferedImage getPortafolio() { return Portafolio;}
    public BufferedImage getPortafolio2() { return Portafolio2;}
    public BufferedImage getScoreBoard(){return ScoreBoard;}

    //Devuelve un imagen del Portafolio de imagenes
    public BufferedImage obtenerImagen(int col, int ren,int ancho, int alto) {
        // 64 pixeles alto y 192 pixeles ancho
        BufferedImage img = null;
        img = Portafolio.getSubimage((col * 192) - 192, (ren * 64) - 64, ancho, alto);

        return img;
    }
    public BufferedImage obtenerImagen2(int col, int ren,int ancho, int alto) {
        // 64 pixeles alto y 192 pixeles ancho
        BufferedImage img = null;
        img = Portafolio2.getSubimage((col * 192) - 192, (ren * 64) - 64, ancho, alto);

        return img;
    }
}
