package retro_ritmo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.util.LinkedList;
import java.io.*;

public class Ventana extends JFrame {
    private int numSong = 0;
    private String nombreArchivo = "";
    private Canvas lienzo;
    private Menu menu = new Menu();  //menu principal
    private MenuSeleccion menuSel = new MenuSeleccion();  //menu canciones
    private MultijugadorOpc multOpc = new MultijugadorOpc(); //Multijugador (local o online)
    private Ajustes ajustes = new Ajustes();  //ajustes
    private LinkedList<Cuerda> C = new LinkedList<Cuerda>();//animacion asthetic
    private LinkedList<Notas> N = new LinkedList<Notas>();// notas
    private LinkedList<Notas> N2 = new LinkedList<Notas>();// notas
    private LinkedList<Notas> N3 = new LinkedList<Notas>();// notas PARA CARGAR
    private LinkedList<Notas> N4 = new LinkedList<Notas>();
    private Jugador jugador = new Jugador(0); //puntuaje--------------------------------------
    private Jugador jugador2 = new Jugador(0);
    private Tablero tablero = new Tablero();//tablero de puntuajes------------------------------------
    private KeyboardInput mando = new KeyboardInput(); //control
    private KeyboardInput mando2 = new KeyboardInput();
    Notas notas;
    Notas notas2;
    Notas notas4;
    Cuerda cuerda;

    private int tiempo;
    private long tiempoFinal = 0;
    private int cont = 1;
    private int tiempoCancion;
    private boolean Spam = false;
    private boolean Spam2 = false;

    public static enum ESTADO {
        MENU,           //menu principal
        SELECCION,      //menu canciones
        JUEGO,
        JUEGO2,//jugando con cancion
        AJUSTES,        //dentro del juego
        CARGAR,         //editando aparicion de teclas
        MULTIJUGADOR    //multijugador
    }
    //MULTIJUGADOR SELECCION
    public static enum MULTIJUGADOR{Local,Online,Ninguno}
    //EXTRAS
    public static enum SCORE{Activado, Desactivado}
    public static enum AJUSTES {Activado, Desactivado}
    public static enum CARGAR{Activado, Descactivado}
    //Cambiar teclas (AJUSTES)
    public static enum CambiandoTECLA1 {SI, NO}
    public static enum CambiandoTECLA2 {SI, NO}
    public static enum CambiandoTECLA3 {SI, NO}
    public static enum CambiandoTECLA4 {SI, NO}
    public static enum CambiandoTECLA5 {SI, NO}
    public static enum CambiandoTECLA6 {SI, NO}
    public static enum CambiandoTECLA7 {SI, NO}
    public static enum CambiandoTECLA8 {SI, NO}
    //Estado del JUEGO (CARGAR)
    public static enum PAUSA { Activado, Desactivado}
    public static enum TIEMPO{Pausa, Despausa}
    public static enum ADELANTAR{Activado, Desactivado}
    public static enum ATRASAR{Activado, Desactivado}
    public static enum GUARDAR{Activado, Desactivado}
    //TECLAS
    public static enum TECLA1{Activado, Desactivado}
    public static enum TECLA2{Activado, Desactivado}
    public static enum TECLA3{Activado, Desactivado}
    public static enum TECLA4{Activado, Desactivado}
    public static enum TECLA5{Activado, Desactivado}
    public static enum TECLA6{Activado, Desactivado}
    public static enum TECLA7{Activado, Desactivado}
    public static enum TECLA8{Activado, Desactivado}

    //Cargar
    public static enum AnadirTECLA1{Activado, Desactivado}
    public static enum AnadirTECLA2{Activado, Desactivado}
    public static enum AnadirTECLA3{Activado, Desactivado}
    public static enum AnadirTECLA4{Activado, Desactivado}
    public static enum BorrarTECLA{Activado, Desactivado}

    public static enum CUERDA{Activado, Desactivado}
    public static enum ANTISPAM{Activado, Desactivado}
    public static enum FALLOTECLA{Activado, Desactivado}

    public static enum CANCION1{Activado, Desactivado}
    public static enum CANCION2{Activado, Desactivado}
    public static enum CANCION3{Activado, Desactivado}

    public static ESTADO Estado = ESTADO.MENU;
    public static AJUSTES Ajustes = AJUSTES.Desactivado;
    public static SCORE Puntuacion = SCORE.Desactivado;
    public static CARGAR Cargar = CARGAR.Descactivado;
    public static MULTIJUGADOR Multijugador = MULTIJUGADOR.Ninguno;
    public static CambiandoTECLA1 CTecla1 = CambiandoTECLA1.NO;
    public static CambiandoTECLA2 CTecla2 = CambiandoTECLA2.NO;
    public static CambiandoTECLA3 CTecla3 = CambiandoTECLA3.NO;
    public static CambiandoTECLA4 CTecla4 = CambiandoTECLA4.NO;
    public static CambiandoTECLA5 CTecla5 = CambiandoTECLA5.NO;
    public static CambiandoTECLA6 CTecla6 = CambiandoTECLA6.NO;
    public static CambiandoTECLA7 CTecla7 = CambiandoTECLA7.NO;
    public static CambiandoTECLA8 CTecla8 = CambiandoTECLA8.NO;

    public static PAUSA Pausa = PAUSA.Desactivado;
    public static TIEMPO Tiempo = TIEMPO.Despausa;
    public static ADELANTAR Adelantar = ADELANTAR.Desactivado;
    public static ATRASAR Atrasar = ATRASAR.Desactivado;
    public static GUARDAR Guardar = GUARDAR.Desactivado;
    //TECLAS
    public static TECLA1 Tecla1 = TECLA1.Desactivado;
    public static TECLA2 Tecla2 = TECLA2.Desactivado;
    public static TECLA3 Tecla3 = TECLA3.Desactivado;
    public static TECLA4 Tecla4 = TECLA4.Desactivado;
    public static TECLA5 Tecla5 = TECLA5.Desactivado;
    public static TECLA6 Tecla6 = TECLA6.Desactivado;
    public static TECLA7 Tecla7 = TECLA7.Desactivado;
    public static TECLA8 Tecla8 = TECLA8.Desactivado;
    public static CUERDA CuerdaEstado = CUERDA.Desactivado;
    public static ANTISPAM ATecla1 = ANTISPAM.Desactivado;
    public static ANTISPAM ATecla2 = ANTISPAM.Desactivado;
    public static ANTISPAM ATecla3 = ANTISPAM.Desactivado;
    public static ANTISPAM ATecla4 = ANTISPAM.Desactivado;
    public static ANTISPAM ATecla5 = ANTISPAM.Desactivado;
    public static ANTISPAM ATecla6 = ANTISPAM.Desactivado;
    public static ANTISPAM ATecla7 = ANTISPAM.Desactivado;
    public static ANTISPAM ATecla8 = ANTISPAM.Desactivado;
    public static FALLOTECLA FalloTecla1 = FALLOTECLA.Activado;
    public static FALLOTECLA FalloTecla2 = FALLOTECLA.Activado;
    public static FALLOTECLA FalloTecla3 = FALLOTECLA.Activado;
    public static FALLOTECLA FalloTecla4 = FALLOTECLA.Activado;
    public static FALLOTECLA FalloTecla5 = FALLOTECLA.Activado;
    public static FALLOTECLA FalloTecla6 = FALLOTECLA.Activado;
    public static FALLOTECLA FalloTecla7 = FALLOTECLA.Activado;
    public static FALLOTECLA FalloTecla8 = FALLOTECLA.Activado;
    public static AnadirTECLA1 AnadirTecla1 = AnadirTECLA1.Desactivado;
    public static AnadirTECLA2 AnadirTecla2 = AnadirTECLA2.Desactivado;
    public static AnadirTECLA3 AnadirTecla3 = AnadirTECLA3.Desactivado;
    public static AnadirTECLA4 AnadirTecla4 = AnadirTECLA4.Desactivado;
    public static BorrarTECLA BorrarTecla = BorrarTECLA.Desactivado;

    //Leer Teclas de las canciones
    public static CANCION1 Cancion1 = CANCION1.Desactivado;
    public static CANCION2 Cancion2 = CANCION2.Desactivado;
    public static CANCION3 Cancion3 = CANCION3.Desactivado;


    public Ventana(int ancho, int alto) {
        setTitle("RETRO RITMO");  //nombre de la ventana
        setDefaultCloseOperation(EXIT_ON_CLOSE); //cuando el usuario cierre la ventana, termina el proyecto
        setResizable(false); //la ventana no puede ser redimensionada por el usuario

        lienzo = new Canvas();
        lienzo.setPreferredSize(new Dimension(ancho, alto));
        lienzo.setFocusable(true); //mantener true para deteccion de teclado
        lienzo.addMouseListener(new MouseInput());
        lienzo.addKeyListener(new KeyboardInput());

        add(lienzo);
        pack();

        lienzo.createBufferStrategy(3); //varias pantallas, para que no parpadee

        setLocationRelativeTo(null); //la ventana estará centrada
        setVisible(true);
    }

    public void render(Juego juego) {
        BufferStrategy bufferStrategy = lienzo.getBufferStrategy();
        Graphics graphics = bufferStrategy.getDrawGraphics(); //objeto gráfico

        //Fondo del MENU
        if(juego.getFondo1() != null && Estado == ESTADO.MENU) {
            graphics.drawImage(juego.getFondo1(), 0, 0, lienzo.getWidth(), lienzo.getHeight(), null); //muestra la imagen
            juego.iniciarMusica(0);
            juego.reiniciarMusica(1);
            juego.reiniciarMusica(2);
            juego.reiniciarMusica(3);
            tiempo = 0;
            cont = 1;
            N2.clear();
            N3.clear();
            N4.clear();
            C.clear();
            Multijugador = Multijugador.Ninguno;
        } else {
            graphics.setColor(Color.BLACK); //color
            graphics.fillRect(0,0, lienzo.getWidth(), lienzo.getHeight()); //rectángulo //ESTO LLENA PANTALLA DE NEGRO
        }

        //Fondo CANCIONES
        if(juego.getFondo1() != null && Estado == ESTADO.SELECCION) {
            graphics.drawImage(juego.getFondo1(), 0, 0, lienzo.getWidth(), lienzo.getHeight(), null);
        }
        //Fondo CANCIONES
        if(juego.getFondo1() != null && Estado == ESTADO.MULTIJUGADOR) {
            graphics.drawImage(juego.getFondo1(), 0, 0, lienzo.getWidth(), lienzo.getHeight(), null);
        }
        //Fondo AJUSTES
        if(juego.getFondo1() != null && Estado == ESTADO.AJUSTES) {
            graphics.drawImage(juego.getFondo1(), 0 ,0, lienzo.getWidth(), lienzo.getHeight(), null);
        }
        //Fondo CARGAR seleccion
        if(juego.getFondo1() != null && Estado == ESTADO.CARGAR && Cargar == CARGAR.Descactivado) {
            graphics.drawImage(juego.getFondo1(), 0 ,0, lienzo.getWidth(), lienzo.getHeight(), null);
        }
        if(juego.getFondo4() != null && Estado == ESTADO.CARGAR && Cargar == CARGAR.Activado) {
            graphics.drawImage(juego.getFondo4(), 0 ,0, lienzo.getWidth(), lienzo.getHeight(), null);
            editarNotas(juego,numSong,graphics); //edita las notas
        }
        //FONDO modo solitario NO pausado
        if(juego.getFondo2() != null && Estado == ESTADO.JUEGO && Pausa == PAUSA.Desactivado) {
            juego.reiniciarMusica(0);
            mando.pollController(); //para ver si hay un control
            if(numSong == 1) {
                juego.iniciarMusica(1);
                juego.detenerMusica(2);
                juego.detenerMusica(3);
            } else if(numSong == 2) {
                juego.iniciarMusica(2);
                juego.detenerMusica(3);
                juego.detenerMusica(1);
            } else if(numSong == 3){
                juego.iniciarMusica(3);
                juego.detenerMusica(2);
                juego.detenerMusica(1);
            }
            graphics.drawImage(juego.getFondo2(), 0, 0, lienzo.getWidth(), lienzo.getHeight(), null); //muestra la imagen
        }
        //FONDO modo solitario SI pausado
        if(juego.getFondo3() != null && Estado == ESTADO.JUEGO && Pausa == PAUSA.Activado) {
            graphics.drawImage(juego.getFondo3(), 0, 0, lienzo.getWidth(), lienzo.getHeight(), null); //muestra la imagen
            //PAUSAR MUSICA
            mando.pollController();
            juego.detenerMusica(1);
            juego.detenerMusica(2);
            juego.detenerMusica(3);
        }
        //FONDO modo multijugador NO pausado
        if(juego.getFondo2() != null && Estado == ESTADO.JUEGO2 && Pausa == PAUSA.Desactivado
                && Ventana.Multijugador == Ventana.MULTIJUGADOR.Local) {
            juego.reiniciarMusica(0);
            mando.pollController(); //para ver si hay un control
            mando2.pollController2();
            if(numSong == 1) {
                juego.iniciarMusica(1);
                juego.detenerMusica(2);
                juego.detenerMusica(3);
            } else if(numSong == 2) {
                juego.iniciarMusica(2);
                juego.detenerMusica(3);
                juego.detenerMusica(1);
            } else if(numSong == 3){
                juego.iniciarMusica(3);
                juego.detenerMusica(2);
                juego.detenerMusica(1);
            }
            graphics.drawImage(juego.getFondo6(), 0, 0, lienzo.getWidth(), lienzo.getHeight(), null); //muestra la imagen
        }
        //FONDO modo multijugador SI pausado
        if(juego.getFondo3() != null && Estado == ESTADO.JUEGO2 && Pausa == PAUSA.Activado
                && Ventana.Multijugador == Ventana.MULTIJUGADOR.Local) {
            graphics.drawImage(juego.getFondo3(), 0, 0, lienzo.getWidth(), lienzo.getHeight(), null); //muestra la imagen
            //PAUSAR MUSICA
            mando.pollController();
            mando2.pollController2();
            juego.detenerMusica(1);
            juego.detenerMusica(2);
            juego.detenerMusica(3);
        }

        //LEE ARCHIVO BIN DE TECLAS(JUGAR)------------------------------------------------------------------------------
        if(Cancion1 == CANCION1.Activado && Cargar == CARGAR.Descactivado && Estado == ESTADO.JUEGO){
            nombreArchivo = "cancion1.bin";
            N = leerNotas(nombreArchivo,juego);//lee notas
            numSong = 1;
            juego.iniciarMusica(1);
            Cancion1 = CANCION1.Desactivado;
            jugador = new Jugador(0);//crea nuevo jugador
            tiempoCancion = 292;//DURACION DEL CANCION X 4
        }
        if(Cancion2 == CANCION2.Activado && Cargar == CARGAR.Descactivado && Estado == ESTADO.JUEGO){
            nombreArchivo = "cancion2.bin";
            N = leerNotas(nombreArchivo,juego);//lee notas
            numSong = 2;
            juego.iniciarMusica(2);
            Cancion2 = CANCION2.Desactivado;
            jugador = new Jugador(0);//crea nuevo jugador
            tiempoCancion = 628;//DURACION DEL CANCION X 4
        }
        if(Cancion3 == CANCION3.Activado && Cargar == CARGAR.Descactivado && Estado == ESTADO.JUEGO){
            nombreArchivo = "cancion3.bin";
            N = leerNotas(nombreArchivo,juego);//lee notas
            numSong = 3;
            juego.iniciarMusica(3);
            Cancion3 = CANCION3.Desactivado;
            jugador = new Jugador(0);//crea nuevo jugador
            tiempoCancion = 848;//DURACION DEL CANCION X 4
        }

        //LEE ARCHIVO BIN DE TECLAS(JUGAR multi)------------------------------------------------------------------------------
        if(Cancion1 == CANCION1.Activado && Cargar == CARGAR.Descactivado && Estado == ESTADO.JUEGO2){
            nombreArchivo = "cancion1.bin";
            N = leerNotas(nombreArchivo,juego);//lee notas
            numSong = 1;
            juego.iniciarMusica(1);
            Cancion1 = CANCION1.Desactivado;
            jugador = new Jugador(0);//crea nuevo jugador
            jugador2 = new Jugador(0);
            tiempoCancion = 292;//DURACION DEL CANCION X 4
        }
        if(Cancion2 == CANCION2.Activado && Cargar == CARGAR.Descactivado && Estado == ESTADO.JUEGO2){
            nombreArchivo = "cancion2.bin";
            N = leerNotas(nombreArchivo,juego);//lee notas
            numSong = 2;
            juego.iniciarMusica(2);
            Cancion2 = CANCION2.Desactivado;
            jugador = new Jugador(0);//crea nuevo jugador
            jugador2 = new Jugador(0);
            tiempoCancion = 628;//DURACION DEL CANCION X 4
        }
        if(Cancion3 == CANCION3.Activado && Cargar == CARGAR.Descactivado && Estado == ESTADO.JUEGO2){
            nombreArchivo = "cancion3.bin";
            N = leerNotas(nombreArchivo,juego);//lee notas
            numSong = 3;
            juego.iniciarMusica(3);
            Cancion3 = CANCION3.Desactivado;
            jugador = new Jugador(0);//crea nuevo jugador
            jugador2 = new Jugador(0);
            tiempoCancion = 848;//DURACION DEL CANCION X 4
        }

        //ESCRIBE ARCHIVO BIN DE TECLAS (CARGAR)-------------------------------------------------------------------------------
        if(Cancion1 == CANCION1.Activado && Cargar == CARGAR.Activado){
            nombreArchivo = "cancion1.bin";
            N = leerNotas(nombreArchivo,juego);//lee notas
            N3 = N;
            numSong = 1;
            juego.iniciarMusica(1);
            Cancion1 = CANCION1.Desactivado;
            tiempoCancion = 292;//DURACION DEL CANCION X 4
        }
        if(Cancion2 == CANCION2.Activado && Cargar == CARGAR.Activado){
            nombreArchivo = "cancion2.bin";
            N = leerNotas(nombreArchivo,juego);//lee notas
            N3 = N;
            numSong = 2;
            juego.iniciarMusica(2);
            Cancion2 = CANCION2.Desactivado;
            tiempoCancion = 628;//DURACION DEL CANCION X 4
        }
        if(Cancion3 == CANCION3.Activado && Cargar == CARGAR.Activado){
            nombreArchivo = "cancion3.bin";
            N = leerNotas(nombreArchivo,juego);//lee notas
            N3 = N;
            numSong = 3;
            juego.iniciarMusica(3);
            Cancion3 = CANCION3.Desactivado;
            tiempoCancion = 848;//DURACION DEL CANCION X 4
        }
        //JUEGO INTERACTUABLE
        if(juego.getPortafolio() != null && Estado == ESTADO.JUEGO && Pausa == PAUSA.Desactivado && Puntuacion == SCORE.Desactivado) {
            Font fnt0 = new Font("Comic Sans Ms", Font.BOLD |  Font.ITALIC, 50);
            graphics.setFont(fnt0);
            graphics.setColor(Color.cyan);
            graphics.drawString(String.valueOf(jugador.getPuntuaje()), 5,100);
            graphics.setColor(Color.orange);
            if(jugador.getCombo() < 11){
                graphics.drawString("x1", 5,160);
            }else if(jugador.getCombo() < 21 && jugador.getCombo() >= 11){
                graphics.drawString("x2", 5,160);
            }else if(jugador.getCombo() < 31 && jugador.getCombo() >= 21){
                graphics.drawString("x3", 5,160);
            }else if(jugador.getCombo() >= 31 ){
                graphics.drawString("x4", 5,160);
            }
            FalloTecla1 = FALLOTECLA.Activado;
            FalloTecla2 = FALLOTECLA.Activado;
            FalloTecla3 = FALLOTECLA.Activado;
            FalloTecla4 = FALLOTECLA.Activado;

            //TECLADO 1 FUNCIONAMIENTO
            if(Tecla1 == TECLA1.Activado) {
                graphics.drawImage(juego.obtenerImagen(1, 1, 192, 64), 181, 611, null); //muestra la imagen
                if(ATecla1 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N2.size(); i++) { // si presionas al momento correcto elimina la nota
                        notas2 = N2.get(i);
                        if (notas2.getY() >= 560 && notas2.getY() <= 670 && notas2.getX() == 181) {
                            N2.remove(i); //elimina nota
                            jugador.addCombo(); // combo +1
                            jugador.sumaBasica(); //Suma puntos
                            FalloTecla1 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla1 == FALLOTECLA.Activado){ jugador.resetCombo();}
                }
                ATecla1 = ANTISPAM.Activado;
            }
            //TECLADO 2 FUNCIONAMIENTO
            if(Tecla2 == TECLA2.Activado) {
                graphics.drawImage(juego.obtenerImagen(2, 1, 192, 64), 341, 611, null); //muestra la imagen
                if(ATecla2 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N2.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas2 = N2.get(i);
                        if (notas2.getY() >= 560 && notas2.getY() <= 670 && notas2.getX() == 341) {
                            N2.remove(i); //elimina nota
                            jugador.addCombo(); // combo +1
                            jugador.sumaBasica(); //Suma puntos
                            FalloTecla2 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla2 == FALLOTECLA.Activado){ jugador.resetCombo();}
                }
                ATecla2 = ANTISPAM.Activado;
            }
            //TECLADO 3 FUNCIONAMIENTO
            if(Tecla3 == TECLA3.Activado) {
                graphics.drawImage(juego.obtenerImagen(3, 1, 192, 64), 503, 611, null); //muestra la imagen
                if(ATecla3 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N2.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas2 = N2.get(i);
                        if (notas2.getY() >= 560 && notas2.getY() <= 670 && notas2.getX() == 503) {
                            N2.remove(i); //elimina nota
                            jugador.addCombo(); // combo +1
                            jugador.sumaBasica(); //Suma puntos
                            FalloTecla3 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla3 == FALLOTECLA.Activado){ jugador.resetCombo();}
                }
                ATecla3 = ANTISPAM.Activado;
            }
            //TECLADO 4 FUNCIONAMIENTO
            if(Tecla4 == TECLA4.Activado) {
                graphics.drawImage(juego.obtenerImagen(4, 1, 192, 64), 664, 611, null); //muestra la imagen
                if(ATecla4 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N2.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas2 = N2.get(i);
                        if (notas2.getY() >= 560 && notas2.getY() <= 670 && notas2.getX() == 664) {
                            N2.remove(i); //elimina nota
                            jugador.addCombo(); // combo +1
                            jugador.sumaBasica(); //Suma puntos
                            FalloTecla4 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla4 == FALLOTECLA.Activado){ jugador.resetCombo();}
                }
                ATecla4 = ANTISPAM.Activado;
            }

            //CONTADOR
            long currentTime = System.currentTimeMillis();
            if (currentTime - tiempoFinal >= 250/*CONTADOR*/) { //0.25 segundo ha passed (120bpm)
                tiempo++;
                tiempoFinal = currentTime; // actualiza tiempoFinal
                if(tiempo == 8 * cont) {
                    this.cont++;
                    Ventana.CuerdaEstado = Ventana.CUERDA.Activado;
                }
            }
            //PUNTUACION (FIN DEL CANCION)
            if(tiempo >= tiempoCancion){
                Puntuacion = SCORE.Activado;
                tablero.agregarJugador(jugador);
                jugador = tablero.getElMejor();
            }
            //CUERDA
            for(int i = 0; i < C.size() ;i++){
                cuerda = C.get(i);
                cuerda.tick();
                if(cuerda.getY() >= 620){
                    C.remove(i);
                }else{
                    cuerda.dibujar(graphics);
                }
            }
            //APARICION DE NOTAS
            for(int i = 0; i < N.size() ;i++){
                notas = N.get(i);
               if((int)notas.getTiempo() == tiempo){
                   N2.add(N.get(i));
                   N.remove(i);
               }
            }
            //NOTAS IGNORADAS
            for(int i = 0; i < N2.size() ;i++){
                notas2 = N2.get(i);
                notas2.tick();
                if(notas2.getY() >= 730){
                    N2.remove(i);
                    jugador.resetCombo();
                }else{
                    notas2.dibujar(graphics);
                }
            }
            //APARICION DE CUERDAS
            if(CuerdaEstado == CUERDA.Activado){
                cuerda = new Cuerda(juego);
                C.add(cuerda);
                CuerdaEstado = CUERDA.Desactivado;
            }
        }

        //***************************JUEGO MULTIJUGADOR**********+**********************************+
        if(juego.getPortafolio() != null && Estado == ESTADO.JUEGO2 && Pausa == PAUSA.Desactivado && Puntuacion == SCORE.Desactivado
                && Ventana.Multijugador == Ventana.MULTIJUGADOR.Local) {
            Font fnt0 = new Font("Comic Sans Ms", Font.BOLD | Font.ITALIC, 40);
            graphics.setFont(fnt0);
            graphics.setColor(Color.cyan);
            graphics.drawString("Puntaje: " + String.valueOf(jugador.getPuntuaje()), 10, 40);
            graphics.drawString("Puntaje: " + String.valueOf(jugador2.getPuntuaje()), 700, 40);
            graphics.setColor(Color.orange);

            //JUGADOR 1
            if (jugador.getCombo() < 11) {
                graphics.drawString("x1", 10, 90);
            } else if (jugador.getCombo() < 21 && jugador.getCombo() >= 11) {
                graphics.drawString("x2", 10, 90);
            } else if (jugador.getCombo() < 31 && jugador.getCombo() >= 21) {
                graphics.drawString("x3", 10, 90);
            } else if (jugador.getCombo() >= 31) {
                graphics.drawString("x4", 10, 90);
            }
            //JUGADOR 2
            if (jugador2.getCombo() < 11) {
                graphics.drawString("x1", 700, 90);
            } else if (jugador2.getCombo() < 21 && jugador2.getCombo() >= 11) {
                graphics.drawString("x2", 700, 90);
            } else if (jugador2.getCombo() < 31 && jugador2.getCombo() >= 21) {
                graphics.drawString("x3", 700, 90);
            } else if (jugador2.getCombo() >= 31) {
                graphics.drawString("x4", 700, 90);
            }

            FalloTecla1 = FALLOTECLA.Activado;
            FalloTecla2 = FALLOTECLA.Activado;
            FalloTecla3 = FALLOTECLA.Activado;
            FalloTecla4 = FALLOTECLA.Activado;
            FalloTecla5 = FALLOTECLA.Activado;
            FalloTecla6 = FALLOTECLA.Activado;
            FalloTecla7 = FALLOTECLA.Activado;
            FalloTecla8 = FALLOTECLA.Activado;

            //TECLADO 1 FUNCIONAMIENTO
            if(Tecla1 == TECLA1.Activado) {
                graphics.drawImage(juego.obtenerImagen2(1, 1, 192, 64), 2, 647, null); //muestra la imagen
                if(ATecla1 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N2.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas2 = N2.get(i);
                        if (notas2.getY() >= 580 && notas2.getY() <= 680 && notas2.getX() == 2) {
                            N2.remove(i); //elimina nota
                            jugador.addCombo(); // combo +1
                            jugador.sumaBasica(); //Suma puntos
                            FalloTecla1 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla1 == FALLOTECLA.Activado){ jugador.resetCombo();}
                }
                ATecla1 = ANTISPAM.Activado;
            }
            //TECLADO 2 FUNCIONAMIENTO
            if(Tecla2 == TECLA2.Activado) {
                graphics.drawImage(juego.obtenerImagen2(2, 1, 192, 64), 110, 647, null); //muestra la imagen
                if(ATecla2 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N2.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas2 = N2.get(i);
                        if (notas2.getY() >= 580 && notas2.getY() <= 680 && notas2.getX() == 110) {
                            N2.remove(i); //elimina nota
                            jugador.addCombo(); // combo +1
                            jugador.sumaBasica(); //Suma puntos
                            FalloTecla2 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla2 == FALLOTECLA.Activado){ jugador.resetCombo();}
                }
                ATecla2 = ANTISPAM.Activado;
            }
            //TECLADO 3 FUNCIONAMIENTO
            if(Tecla3 == TECLA3.Activado) {
                graphics.drawImage(juego.obtenerImagen2(3, 1, 192, 64), 220, 647, null); //muestra la imagen
                if(ATecla3 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N2.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas2 = N2.get(i);
                        if (notas2.getY() >= 580 && notas2.getY() <= 680 && notas2.getX() == 220) {
                            N2.remove(i); //elimina nota
                            jugador.addCombo(); // combo +1
                            jugador.sumaBasica(); //Suma puntos
                            FalloTecla3 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla3 == FALLOTECLA.Activado){ jugador.resetCombo();}
                }
                ATecla3 = ANTISPAM.Activado;
            }
            //TECLADO 4 FUNCIONAMIENTO
            if(Tecla4 == TECLA4.Activado) {
                graphics.drawImage(juego.obtenerImagen2(4, 1, 192, 64), 329, 647, null); //muestra la imagen
                if(ATecla4 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N2.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas2 = N2.get(i);
                        if (notas2.getY() >= 580 && notas2.getY() <= 680 && notas2.getX() == 329) {
                            N2.remove(i); //elimina nota
                            jugador.addCombo(); // combo +1
                            jugador.sumaBasica(); //Suma puntos
                            FalloTecla4 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla4 == FALLOTECLA.Activado){ jugador.resetCombo();}
                }
                ATecla4 = ANTISPAM.Activado;
            }

            //TECLADO 5 FUNCIONAMIENTO
            if(Tecla5 == TECLA5.Activado) {
                graphics.drawImage(juego.obtenerImagen2(1, 1, 192, 64), 508, 647, null); //muestra la imagen
                if(ATecla5 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N4.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas4 = N4.get(i);
                        if (notas4.getY() >= 580 && notas4.getY() <= 680 && notas4.getX() == 508) {
                            N4.remove(i); //elimina nota
                            jugador2.addCombo(); // combo +1
                            jugador2.sumaBasica(); //Suma puntos
                            FalloTecla5 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla5 == FALLOTECLA.Activado){ jugador2.resetCombo();}
                }
                ATecla5 = ANTISPAM.Activado;
            }
            //TECLADO 6 FUNCIONAMIENTO
            if(Tecla6 == TECLA6.Activado) {
                graphics.drawImage(juego.obtenerImagen2(2, 1, 192, 64), 617, 647, null); //muestra la imagen
                if(ATecla6 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N4.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas4 = N4.get(i);
                        if (notas4.getY() >= 580 && notas4.getY() <= 680 && notas4.getX() == 617) {
                            N4.remove(i); //elimina nota
                            jugador2.addCombo(); // combo +1
                            jugador2.sumaBasica(); //Suma puntos
                            FalloTecla6 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla6 == FALLOTECLA.Activado){ jugador2.resetCombo();}
                }
                ATecla6 = ANTISPAM.Activado;
            }
            //TECLADO 7 FUNCIONAMIENTO
            if(Tecla7 == TECLA7.Activado) {
                graphics.drawImage(juego.obtenerImagen2(3, 1, 192, 64), 727, 647, null); //muestra la imagen
                if(ATecla7 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N4.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas4 = N4.get(i);
                        if (notas4.getY() >= 580 && notas4.getY() <= 680 && notas4.getX() == 727) {
                            N4.remove(i); //elimina nota
                            jugador2.addCombo(); // combo +1
                            jugador2.sumaBasica(); //Suma puntos
                            FalloTecla7 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla7 == FALLOTECLA.Activado){ jugador2.resetCombo();}
                }
                ATecla7 = ANTISPAM.Activado;
            }
            //TECLADO 8 FUNCIONAMIENTO
            if(Tecla8 == TECLA8.Activado) {
                graphics.drawImage(juego.obtenerImagen2(4, 1, 192, 64), 836, 647, null); //muestra la imagen
                if(ATecla8 == ANTISPAM.Desactivado) {
                    for (int i = 0; i < N4.size(); i++) { // si presionas al momento correcta elimina la nota
                        notas4 = N4.get(i);
                        if (notas4.getY() >= 580 && notas4.getY() <= 680 && notas4.getX() == 836) {
                            N4.remove(i); //elimina nota
                            jugador2.addCombo(); // combo +1
                            jugador2.sumaBasica(); //Suma puntos
                            FalloTecla8 = FALLOTECLA.Desactivado;
                        }
                    }
                    if(FalloTecla8 == FALLOTECLA.Activado){ jugador2.resetCombo();}
                }
                ATecla8 = ANTISPAM.Activado;
            }

            //CONTADOR
            long currentTime = System.currentTimeMillis();
            if (currentTime - tiempoFinal >= 250/*CONTADOR*/) { //0.25 segundo ha passed (120bpm)
                tiempo++;
                tiempoFinal = currentTime; // actualiza tiempoFinal
                if(tiempo == 8 * cont) {
                    this.cont++;
                    Ventana.CuerdaEstado = Ventana.CUERDA.Activado;
                }
            }

            //PUNTUACION (FIN DEL CANCION)
            if(tiempo >= tiempoCancion){
                Puntuacion = SCORE.Activado;
                tablero.agregarJugador(jugador);
                tablero.agregarJugador(jugador2);
                jugador = tablero.getElMejor();
            }

            //CUERDA
            for(int i = 0; i < C.size() ;i++){
                cuerda = C.get(i);
                cuerda.tickMulti();
                if(cuerda.getY() >= 660){
                    C.remove(i);
                }else{
                    cuerda.dibujar(graphics);
                }
            }
            //APARICION DE NOTAS
            for(int i = 0; i < N.size() ;i++){
                notas = N.get(i);
                if((int)notas.getTiempo() == tiempo){
                    if(notas.getX() == 181){
                        Notas notasN2 = new Notas(juego,181,23,tiempo);
                        notasN2.setX(2);
                        N2.add(notasN2);

                        Notas notasN4 = new Notas(juego,181,23,tiempo);
                        notasN4.setX(508);
                        N4.add(notasN4);
                    }
                    if(notas.getX() == 341){
                        Notas notasN2 = new Notas(juego,341,23,tiempo);
                        notasN2.setX(110);
                        N2.add(notasN2);

                        Notas notasN4 = new Notas(juego,341,23,tiempo);
                        notasN4.setX(617);
                        N4.add(notasN4);
                    }
                    if(notas.getX() == 503){
                        Notas notasN2 = new Notas(juego,503,23,tiempo);
                        notasN2.setX(220);
                        N2.add(notasN2);

                        Notas notasN4 = new Notas(juego,503,23,tiempo);
                        notasN4.setX(727);
                        N4.add(notasN4);
                    }
                    if(notas.getX() == 664){
                        Notas notasN2 = new Notas(juego,664,23,tiempo);
                        notasN2.setX(329);
                        N2.add(notasN2);

                        Notas notasN4 = new Notas(juego,664,23,tiempo);
                        notasN4.setX(836);
                        N4.add(notasN4);
                    }
                    N.remove(i);
                }
            }
            //NOTAS IGNORADAS
            for(int i = 0; i < N2.size(); i++){
                notas2 = N2.get(i);
                notas2.tickMulti();
                if(notas2.getY() >= 730){
                    N2.remove(i);
                    jugador.resetCombo();
                }else{
                    notas2.dibujar(graphics);
                }
            }
            for(int i = 0; i < N4.size() ;i++){
                notas4 = N4.get(i);
                notas4.tickMulti();
                if(notas4.getY() >= 730){
                    N4.remove(i);
                    jugador2.resetCombo();
                }else{
                    notas4.dibujar(graphics);
                }
            }
            //APARICION DE CUERDAS
            if(CuerdaEstado == CUERDA.Activado){
                cuerda = new Cuerda(juego);
                C.add(cuerda);
                CuerdaEstado = CUERDA.Desactivado;
            }
        }

        //FIN DEL CANCION APARECE TABLERO
        if(juego.getPortafolio() != null && (Estado == ESTADO.JUEGO || Estado == ESTADO.JUEGO2) && Pausa == PAUSA.Desactivado && Puntuacion == SCORE.Activado) {
            graphics.drawImage(juego.getScoreBoard(), 300, 70, juego.getScoreBoard().getWidth(), juego.getScoreBoard().getHeight(), null); //muestra la imagen
            try {
                Font fnt0 = Font.createFont(Font.TRUETYPE_FONT, new File("imagine_font.ttf")).deriveFont(25f);
                graphics.setFont(fnt0);
                graphics.setColor(Color.cyan);
                //Salga tabla de puntuaciones con opcion de salir a menu
                graphics.drawString("Best: " + String.valueOf(jugador.getPuntuaje()), 330, 230);
                graphics.setColor(Color.orange);
                int yScore = 260;
                for (Jugador jugadores : tablero.getJugadores()) {
                    graphics.drawString(String.valueOf(jugadores.getPuntuaje()), 330, yScore);
                    yScore += 30;
                }
            } catch (IOException | FontFormatException e){ e.printStackTrace();}
        }

            if(Estado == ESTADO.JUEGO) {
        } else if(Estado == ESTADO.MENU) {
            menu.render(graphics);
        } else if(Estado == ESTADO.SELECCION) {
            menuSel.render(graphics);
        } else if(Estado == ESTADO.AJUSTES) {
            ajustes.render(graphics);
        } else if(Estado == ESTADO.CARGAR && Cargar == CARGAR.Descactivado){
            menuSel.render(graphics);
            } else if(Estado == ESTADO.MULTIJUGADOR && Ventana.Multijugador == MULTIJUGADOR.Ninguno){
                multOpc.render(graphics);
            }else if(Estado == ESTADO.MULTIJUGADOR && Ventana.Multijugador == MULTIJUGADOR.Local){
                menuSel.render(graphics);
            }

        graphics.dispose();
        bufferStrategy.show(); //muestra el buffer que hicimos, lo manda al frente
    }

    public LinkedList<Notas> leerNotas(String nombreArchivo, Juego juego) {
        Notas notas;
        try {
            // Crear un flujo de entrada para leer del archivo binario
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(nombreArchivo));

            while (true) {
                try {
                    double x = dataInputStream.readDouble();
                    double y = dataInputStream.readDouble();
                    long tiempo = dataInputStream.readLong();
                    notas = new Notas(juego,x,y,tiempo);
                    N.add(notas);
                } catch (EOFException E) {
                    break;
                }
            }
            // Cerrar el flujo de entrada
            dataInputStream.close();
        } catch (IOException e) {
            System.err.println("Error al leer del archivo: " + e.getMessage());
        }
        return N;
    }

    public void editarNotas(Juego juego, int numSong, Graphics graphics){
        long currentTime = System.currentTimeMillis();
        if(juego.getFondo2() != null && Pausa == PAUSA.Desactivado && Tiempo == TIEMPO.Despausa) {
            juego.reiniciarMusica(0);
            if(numSong == 1) {
                juego.iniciarMusica(1);
                juego.detenerMusica(2);
                juego.detenerMusica(3);
            } else if(numSong == 2) {
                juego.iniciarMusica(2);
                juego.detenerMusica(3);
                juego.detenerMusica(1);
            } else if(numSong == 3){
                juego.iniciarMusica(3);
                juego.detenerMusica(2);
                juego.detenerMusica(1);
            }
            graphics.drawImage(juego.getFondo4(), 0, 0, lienzo.getWidth(), lienzo.getHeight(), null); //muestra la imagen
        }
        if(juego.getFondo5() != null && Pausa == PAUSA.Activado) {
            graphics.drawImage(juego.getFondo5(), 0, 0, lienzo.getWidth(), lienzo.getHeight(), null); //muestra la imagen
            juego.detenerMusica(1);
            juego.detenerMusica(2);
            juego.detenerMusica(3);
        }
        if(juego.getFondo3() != null && Tiempo == TIEMPO.Pausa) {
            juego.detenerMusica(1);
            juego.detenerMusica(2);
            juego.detenerMusica(3);
        }
        if(juego.getPortafolio() != null && Estado == ESTADO.CARGAR && Pausa == PAUSA.Desactivado
                && Cargar == CARGAR.Activado) {
            try {
                Font fnt0 = Font.createFont(Font.TRUETYPE_FONT, new File("imagine_font.ttf")).deriveFont(25f);
                graphics.setFont(fnt0);
                graphics.setColor(Color.cyan);
                graphics.drawString(" 1 Tick = 0.25 segundos", 20, 100);
                graphics.drawString("Total: " + String.valueOf(tiempoCancion), 20, 120);
                graphics.setColor(Color.orange);
                graphics.drawString("Actual: " + String.valueOf(tiempo), 20, 140);
            } catch (IOException | FontFormatException e){ e.printStackTrace();}
            //CONTADOR
            currentTime = System.currentTimeMillis();

            if (currentTime - tiempoFinal >= 250/*CONTADOR*/&& Tiempo == TIEMPO.Despausa && tiempo < tiempoCancion) { //0.25 segundo ha passed (120bpm)
                tiempo++;
                tiempoFinal = currentTime; // actualiza tiempoFinal
                if(AnadirTecla1 == AnadirTECLA1.Activado ){
                    AnadirTecla1 = AnadirTECLA1.Desactivado;
                    notas = new Notas(juego,181,23,tiempo);
                    N.add(notas);
                }
                if(AnadirTecla2 == AnadirTECLA2.Activado){
                    AnadirTecla2 = AnadirTECLA2.Desactivado;
                    notas = new Notas(juego,341,23,tiempo);
                    N.add(notas);
                }
                if(AnadirTecla3 == AnadirTECLA3.Activado){
                    AnadirTecla3 = AnadirTECLA3.Desactivado;
                    notas = new Notas(juego,503,23,tiempo);
                    N.add(notas);
                }
                if(AnadirTecla4 == AnadirTECLA4.Activado){
                    AnadirTecla4 = AnadirTECLA4.Desactivado;
                    notas = new Notas(juego,664,23,tiempo);
                    N.add(notas);
                }
                //APARICION DE NOTAS
                for (int i = 0; i < N.size(); i++) {
                    notas = N.get(i);
                    if ((int) notas.getTiempo() == tiempo) {
                        N2.add(N.get(i));
                    }
                }
                if (tiempo == 8 * cont) {
                    this.cont++;
                    Ventana.CuerdaEstado = Ventana.CUERDA.Activado;
                }
            }
            //APARICION DE CUERDAS
            for (int i = 0; i < C.size(); i++) {
                if(Tiempo == TIEMPO.Despausa){
                    cuerda.tick();
                }
                cuerda = C.get(i);
                if (cuerda.getY() >= 620) {
                    C.remove(i);
                } else {
                    cuerda.dibujar(graphics);
                }
            }

            //NOTAS IGNORADAS
            for (int i = 0; i < N2.size(); i++) {
                notas2 = N2.get(i);
                if(Tiempo == TIEMPO.Despausa){
                    notas2.tick();
                }
                if (notas2.getY() >= 730) {
                    N2.remove(i);
                } else {
                    notas2.dibujar(graphics);
                }
            }
            //APARICION DE CUERDAS
            if (CuerdaEstado == CUERDA.Activado) {
                cuerda = new Cuerda(juego);
                C.add(cuerda);
                CuerdaEstado = CUERDA.Desactivado;
            }
        }
        //ADELANTAR 6 SEGUNDOS
        if (Adelantar == ADELANTAR.Activado && !Spam && !Spam2){ //SALTO DE 6 SEGUNDOS
            Spam = true;
            tiempo+=24;
            this.cont+=3;
            C.clear();
            N2.clear();
            if(tiempo > tiempoCancion){
                tiempo = tiempoCancion;
            }
            if(cont > (int)tiempoCancion/4){
                cont = (int)tiempoCancion/4;
            }
        }
        if(Adelantar == ADELANTAR.Desactivado){
            Spam = false;
        }
        //ATRASAR 6 SEGUNDOS
        if (Atrasar == ATRASAR.Activado && !Spam2 && !Spam){ //SALTO DE 6 SEGUNDOS //FALTA CONDICIONALES QUE NO PASEN DEL 0 Y LIMITE DEL CANCION
            Spam2 = true;
            tiempo-=24;
            this.cont-=3;
            if(tiempo < 0){
                tiempo = 0;
            }
            if(cont <= 0){
                cont = 1;
            }
            C.clear();
            N2.clear();
            for(int i = 0; i < N.size(); i++){
                N.get(i).setY(23);
            }
        }
        if(Atrasar == ATRASAR.Desactivado){
            Spam2 = false;
        }
        if(BorrarTecla == BorrarTECLA.Activado){ //BORRA TECLA
            BorrarTecla = BorrarTECLA.Desactivado;
            eliminarNota(MouseInput.getX(),MouseInput.getY());
        }
        if(Guardar == GUARDAR.Activado){ //GUARDAR
            GuardarNotas(nombreArchivo);
            try{
                Font fnt0 = Font.createFont(Font.TRUETYPE_FONT, new File("imagine_font.ttf")).deriveFont(70f);
                graphics.setFont(fnt0);
                graphics.setColor(Color.lightGray);
                graphics.drawString(" Saved...", 370, 650);
            } catch (IOException | FontFormatException e){ e.printStackTrace();}
        }
        //TECLADO 1 FUNCIONAMIENTO
        if(Tecla1 == TECLA1.Activado) {
            if(ATecla1 == ANTISPAM.Desactivado) {
                if(tiempo > 9) {
                    notas = new Notas(juego, 181, 23, tiempo - 10);
                    N.add(notas);
                }
            }
            ATecla1 = ANTISPAM.Activado;
        }
        //TECLADO 2 FUNCIONAMIENTO
        if(Tecla2 == TECLA2.Activado) {
            if(ATecla2 == ANTISPAM.Desactivado) {
                if(tiempo > 9) {
                    notas = new Notas(juego, 341, 23, tiempo - 10);
                    N.add(notas);
                }
            }
            ATecla2 = ANTISPAM.Activado;
        }
        //TECLADO 3 FUNCIONAMIENTO
        if(Tecla3 == TECLA3.Activado) {
            if(ATecla3 == ANTISPAM.Desactivado) {
                if(tiempo > 9) {
                    notas = new Notas(juego, 503, 23, tiempo - 10);
                    N.add(notas);
                }
            }
            ATecla3 = ANTISPAM.Activado;
        }
        //TECLADO 4 FUNCIONAMIENTO
        if(Tecla4 == TECLA4.Activado) {
            if(ATecla4 == ANTISPAM.Desactivado) {
                if(tiempo > 9) {
                    notas = new Notas(juego, 664, 23, tiempo - 10);
                    N.add(notas);
                }
            }
            ATecla4 = ANTISPAM.Activado;
        }

    }

    public void eliminarNota(int mx,int my){
        if (my >= 23 && my <= 700){
            if (mx >= 214 && mx <= 334) {
                Spam = true;
                mx = 181;
                for(int i = 0; i < N.size(); i++){
                    notas = N.get(i);
                    if(notas.getX() == mx){
                        if(notas.getY() < my + 40 && notas.getY() > my - 40){
                            N.remove(notas);
                            N2.remove(notas);
                        }
                    }
                }
            }
            //Elimina tecla 2
            if (mx >= 375 && mx <= 490) {
                Spam = true;
                mx = 341;
                for(int i = 0; i < N.size(); i++){
                    notas = N.get(i);
                    if(notas.getX() == mx){
                        if(notas.getY() < my + 40 && notas.getY() > my - 40){
                            N.remove(notas);
                            N2.remove(notas);
                        }
                    }
                }
            }
            //Elimina tecla 3
            if (mx >= 535 && mx <= 660) {
                Spam = true;
                mx = 503;
                for(int i = 0; i < N.size(); i++){
                    notas = N.get(i);
                    if(notas.getX() == mx){
                        if(notas.getY() < my + 40 && notas.getY() > my - 40){
                            N.remove(notas);
                            N2.remove(notas);
                        }
                    }
                }
            }
            //Elimina tecla 4
            if (mx >= 695 && mx <= 825) {
                Spam = true;
                mx = 664;
                for(int i = 0; i < N.size(); i++){
                    notas = N.get(i);
                    if(notas.getX() == mx){
                        if(notas.getY() < my + 40 && notas.getY() > my - 40){
                            N.remove(notas);
                            N2.remove(notas);
                        }
                    }
                }
            }

        }
    }

    public void GuardarNotas( String nombreArchivo){
        for(int i = 0; i < N.size(); i++){
            N.get(i).setY(23);
        }
        try {
            // Crear un flujo de salida para escribir en el archivo binario
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(nombreArchivo));
            for (int i = 0; i < N.size(); i++) {
                // Escribir cada atributo por separado
                dataOutputStream.writeDouble(N.get(i).getX());
                dataOutputStream.writeDouble(N.get(i).getY());
                dataOutputStream.writeLong(N.get(i).getTiempo());
            }
            // Cerrar el flujo de salida
            dataOutputStream.close();
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }

    }

}
