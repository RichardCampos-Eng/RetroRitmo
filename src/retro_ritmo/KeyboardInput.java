package retro_ritmo;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import net.java.games.input.*;

public class KeyboardInput implements KeyListener {

    private static int tecla1 = KeyEvent.VK_A; //Guarda tecla 1 como "A" por default
    private static int tecla2 = KeyEvent.VK_S; //Guarda tecla 2 como "S" por default
    private static int tecla3 = KeyEvent.VK_W; //Guarda tecla 3 como "W" por default
    private static int tecla4 = KeyEvent.VK_D; //Guarda tecla 4 como "D" por default
    private static int tecla5 = KeyEvent.VK_LEFT; //Guarda tecla 5 como "flecha izq" por default
    private static int tecla6 = KeyEvent.VK_DOWN; //Guarda tecla 6 como "flecha abajo" por default
    private static int tecla7 = KeyEvent.VK_UP; //Guarda tecla 7 como "flecha arriba" por default
    private static int tecla8 = KeyEvent.VK_RIGHT; //Guarda tecla 8 como "flecha der" por default
    private boolean Spam = false;
    private Robot robot;
    private Robot robot2;
    private Controller controller;
    private Controller controller2;

    //para no repetir la misma tecla
    private boolean isKeyAssigned(int keyCode) {
        return  keyCode == this.tecla1 ||
                keyCode == this.tecla2 ||
                keyCode == this.tecla3 ||
                keyCode == this.tecla4 ||
                keyCode == this.tecla5 ||
                keyCode == this.tecla6 ||
                keyCode == this.tecla7 ||
                keyCode == this.tecla8;
    }

    //para las flechas
    public static String getKeyDisplayText(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_LEFT:
                return "left";
            case KeyEvent.VK_UP:
                return "up";
            case KeyEvent.VK_RIGHT:
                return "right";
            case KeyEvent.VK_DOWN:
                return "down";
            default:
                return KeyEvent.getKeyText(keyCode); //tecla
        }
    }

    public KeyboardInput() {
        try {
            robot = new Robot();
            robot2 = new Robot();
        } catch (AWTException e) {
            e.printStackTrace();
        }

   Controller[] controllers = ControllerEnvironment.getDefaultEnvironment().getControllers();
        int stickCount = 0;
        for (Controller c : controllers) {
            if (c.getType() == Controller.Type.STICK) {
                if (stickCount == 0) {
                    controller = c;
                } else if (stickCount == 1) {
                    controller2 = c;
                    break;
                }
                stickCount++;
            }
        }
    }

    public void pollController() {
        if (controller != null) {
            controller.poll();
            EventQueue eventQueue = controller.getEventQueue();
            Event event = new Event();

            while (eventQueue.getNextEvent(event)) {
                Component component = event.getComponent();
                if (component != null) {
                    Component.Identifier identifier = component.getIdentifier();
                    float data = event.getValue();

                    if (identifier.equals(Component.Identifier.Axis.POV)) {
                        if (data == 1.0f) {
                            robot.keyPress(tecla1);
                        } else if (data == 0.5f) {
                            robot.keyPress(tecla2);
                        } else {
                            robot.keyRelease(tecla1);
                            robot.keyRelease(tecla2);
                        }
                    } else if (identifier.equals(Component.Identifier.Button._0)) {
                        if (data == 1.0f) {
                            robot.keyPress(tecla3);
                        } else {
                            robot.keyRelease(tecla3);
                        }
                    } else if (identifier.equals(Component.Identifier.Button._2)) {
                        if (data == 1.0f) {
                            robot.keyPress(tecla4);
                        } else {
                            robot.keyRelease(tecla4);
                        }
                    } else if (identifier.equals(Component.Identifier.Button._9)) {
                        if (data == 1.0f) {
                            robot.keyPress(KeyEvent.VK_ESCAPE);
                        } else {
                            robot.keyRelease(KeyEvent.VK_ESCAPE);
                        }
                    }
                }
            }
        }
    }

    public void pollController2() {
        if (controller2 != null) {
            controller2.poll();
            EventQueue eventQueue = controller2.getEventQueue();
            Event event = new Event();

            while (eventQueue.getNextEvent(event)) {
                Component component = event.getComponent();
                if (component != null) {
                    Component.Identifier identifier = component.getIdentifier();
                    float data = event.getValue();

                    if (identifier.equals(Component.Identifier.Axis.POV)) {
                        if (data == 1.0f) {
                            robot2.keyPress(tecla5);
                        } else if (data == 0.5f) {
                            robot2.keyPress(tecla6);
                        } else {
                            robot2.keyRelease(tecla5);
                            robot2.keyRelease(tecla6);
                        }
                    } else if (identifier.equals(Component.Identifier.Button._0)) {
                        if (data == 1.0f) {
                            robot2.keyPress(tecla7);
                        } else {
                            robot2.keyRelease(tecla7);
                        }
                    } else if (identifier.equals(Component.Identifier.Button._2)) {
                        if (data == 1.0f) {
                            robot2.keyPress(tecla8);
                        } else {
                            robot2.keyRelease(tecla8);
                        }
                    } else if (identifier.equals(Component.Identifier.Button._9)) {
                        if (data == 1.0f) {
                            robot2.keyPress(KeyEvent.VK_ESCAPE);
                        } else {
                            robot2.keyRelease(KeyEvent.VK_ESCAPE);
                        }
                    }
                }
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Este metodo es llamado cuando una tecla es presionado (presionar y soltar)
    }

    public void keyPressed(KeyEvent e) {// Este metodo es llamado cuando se presiona una tecla
        //JUEGO*************************************************************************************
        //Presiona Esc para Pausa
        if(e.getKeyCode() == KeyEvent.VK_ESCAPE && !Spam) {
            Spam = true;
            if (Ventana.Estado == Ventana.ESTADO.JUEGO && Ventana.Pausa == Ventana.PAUSA.Desactivado
                    && Ventana.Puntuacion == Ventana.SCORE.Desactivado) {

                Ventana.Pausa = Ventana.PAUSA.Activado;

            } else if (Ventana.Estado == Ventana.ESTADO.JUEGO
                    && Ventana.Pausa == Ventana.PAUSA.Activado
                    && Ventana.Puntuacion == Ventana.SCORE.Desactivado) {

                Ventana.Pausa = Ventana.PAUSA.Desactivado;
            } else if (Ventana.Estado == Ventana.ESTADO.JUEGO2 && Ventana.Pausa == Ventana.Pausa.Desactivado
                          && Ventana.Puntuacion == Ventana.SCORE.Desactivado) {
                Ventana.Pausa = Ventana.PAUSA.Activado;
            } else if (Ventana.Estado == Ventana.ESTADO.JUEGO2
                    && Ventana.Pausa == Ventana.PAUSA.Activado
                    && Ventana.Puntuacion == Ventana.SCORE.Desactivado) {
                Ventana.Pausa = Ventana.PAUSA.Desactivado;
            }
            //CARGAR *******************************************************************************
            if (Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Activado
                    && Ventana.Pausa == Ventana.PAUSA.Desactivado) {

                Ventana.Pausa = Ventana.PAUSA.Activado;

            } else if (Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar ==Ventana.CARGAR.Activado
                    && Ventana.Pausa == Ventana.PAUSA.Activado) {

                Ventana.Pausa = Ventana.PAUSA.Desactivado;
            }
        }
        if(e.getKeyCode() == KeyEvent.VK_SPACE && !Spam) {
            Spam = true;
            if (Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Activado
                    && Ventana.Pausa == Ventana.PAUSA.Desactivado && Ventana.Tiempo == Ventana.TIEMPO.Despausa) {

                Ventana.Tiempo = Ventana.TIEMPO.Pausa;

            } else if (Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar ==Ventana.CARGAR.Activado
                    && Ventana.Pausa == Ventana.PAUSA.Desactivado && Ventana.Tiempo == Ventana.TIEMPO.Pausa) {

                Ventana.Tiempo = Ventana.TIEMPO.Despausa;
            }
        }
        //ADELANTAR (CARGAR)
        if (Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Activado
                && Ventana.Pausa == Ventana.PAUSA.Desactivado && Ventana.Tiempo == Ventana.TIEMPO.Despausa) {
            if (e.getKeyCode() == KeyEvent.VK_RIGHT){
                Spam = true;
                Ventana.Adelantar = Ventana.ADELANTAR.Activado;
            }
            if (e.getKeyCode() == KeyEvent.VK_LEFT){
                Spam = true;
                Ventana.Atrasar = Ventana.ATRASAR.Activado;
            }
        }
        //TECLADO PARA JUGAR
        if((Ventana.Estado == Ventana.ESTADO.JUEGO || Ventana.Estado == Ventana.ESTADO.JUEGO2 ||
                (Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Activado))
                && Ventana.Pausa == Ventana.PAUSA.Desactivado){
            if (e.getKeyCode() == tecla1){
                Ventana.Tecla1 = Ventana.TECLA1.Activado;
            }
            if (e.getKeyCode() == tecla2){
                Ventana.Tecla2 = Ventana.TECLA2.Activado;
            }
            if (e.getKeyCode() == tecla3){
                Ventana.Tecla3 = Ventana.TECLA3.Activado;
            }
            if (e.getKeyCode() == tecla4){
                Ventana.Tecla4 = Ventana.TECLA4.Activado;
            }
            if (e.getKeyCode() == tecla5){
                Ventana.Tecla5 = Ventana.TECLA5.Activado;
            }
            if (e.getKeyCode() == tecla6){
                Ventana.Tecla6 = Ventana.TECLA6.Activado;
            }
            if (e.getKeyCode() == tecla7){
                Ventana.Tecla7 = Ventana.TECLA7.Activado;
            }
            if (e.getKeyCode() == tecla8){
                Ventana.Tecla8 = Ventana.TECLA8.Activado;
            }
        }
        // AJUSTES*************************************************************************************
        if (Ventana.Estado == Ventana.ESTADO.AJUSTES) {
            int newKeyCode = e.getKeyCode();
            if (isKeyAssigned(newKeyCode)) {     //verifica que la tecla no se repita
                return;
            }
            if (Ventana.CTecla1 == Ventana.CambiandoTECLA1.SI) {
                this.tecla1 = newKeyCode;
                Ventana.CTecla1 = Ventana.CambiandoTECLA1.NO;
            } else if (Ventana.CTecla2 == Ventana.CambiandoTECLA2.SI) {
                this.tecla2 = newKeyCode;
                Ventana.CTecla2 = Ventana.CambiandoTECLA2.NO;
            } else if (Ventana.CTecla3 == Ventana.CambiandoTECLA3.SI) {
                this.tecla3 = newKeyCode;
                Ventana.CTecla3 = Ventana.CambiandoTECLA3.NO;
            } else if (Ventana.CTecla4 == Ventana.CambiandoTECLA4.SI) {
                this.tecla4 = newKeyCode;
                Ventana.CTecla4 = Ventana.CambiandoTECLA4.NO;
            } else if (Ventana.CTecla5 == Ventana.CambiandoTECLA5.SI) {
                this.tecla5 = newKeyCode;
                Ventana.CTecla5 = Ventana.CambiandoTECLA5.NO;
            } else if (Ventana.CTecla6 == Ventana.CambiandoTECLA6.SI) {
                this.tecla6 = newKeyCode;
                Ventana.CTecla6 = Ventana.CambiandoTECLA6.NO;
            } else if (Ventana.CTecla7 == Ventana.CambiandoTECLA7.SI) {
                this.tecla7 = newKeyCode;
                Ventana.CTecla7 = Ventana.CambiandoTECLA7.NO;
            } else if (Ventana.CTecla8 == Ventana.CambiandoTECLA8.SI) {
                this.tecla8 = newKeyCode;
                Ventana.CTecla8 = Ventana.CambiandoTECLA8.NO;
            }
        }
    }

    public void keyReleased(KeyEvent e) {
        //JUEGO*************************************************************************************
        // Este metodo es llamado cuando se suelta la tecla
        if (e.getKeyCode() == tecla1){
            Ventana.Tecla1 = Ventana.TECLA1.Desactivado;
            Ventana.ATecla1 = Ventana.ANTISPAM.Desactivado;
        }
        if (e.getKeyCode() == tecla2){
            Ventana.Tecla2 = Ventana.TECLA2.Desactivado;
            Ventana.ATecla2 = Ventana.ANTISPAM.Desactivado;
        }
        if (e.getKeyCode() == tecla3){
            Ventana.Tecla3 = Ventana.TECLA3.Desactivado;
            Ventana.ATecla3 = Ventana.ANTISPAM.Desactivado;
        }
        if (e.getKeyCode() == tecla4){
            Ventana.Tecla4 = Ventana.TECLA4.Desactivado;
            Ventana.ATecla4 = Ventana.ANTISPAM.Desactivado;
        }
        if (e.getKeyCode() == tecla5){
            Ventana.Tecla5 = Ventana.TECLA5.Desactivado;
            Ventana.ATecla5 = Ventana.ANTISPAM.Desactivado;
        }
        if (e.getKeyCode() == tecla6){
            Ventana.Tecla6 = Ventana.TECLA6.Desactivado;
            Ventana.ATecla6 = Ventana.ANTISPAM.Desactivado;
        }
        if (e.getKeyCode() == tecla7){
            Ventana.Tecla7 = Ventana.TECLA7.Desactivado;
            Ventana.ATecla7 = Ventana.ANTISPAM.Desactivado;
        }
        if (e.getKeyCode() == tecla8){
            Ventana.Tecla8 = Ventana.TECLA8.Desactivado;
            Ventana.ATecla8 = Ventana.ANTISPAM.Desactivado;
        }
        if(e.getKeyCode() == KeyEvent.VK_ESCAPE){
            Spam = false;
        }
        if(e.getKeyCode() == KeyEvent.VK_SPACE){
            Spam = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT){
            Spam = false;
            Ventana.Adelantar = Ventana.ADELANTAR.Desactivado;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT){
            Spam = false;
            Ventana.Atrasar = Ventana.ATRASAR.Desactivado;
        }
    }

    //Getters
    public static int getTecla1(){return KeyboardInput.tecla1;}
    public static int getTecla2(){return KeyboardInput.tecla2;}
    public static int getTecla3(){return KeyboardInput.tecla3;}
    public static int getTecla4(){return KeyboardInput.tecla4;}
    public static int getTecla5(){return KeyboardInput.tecla5;}
    public static int getTecla6(){return KeyboardInput.tecla6;}
    public static int getTecla7(){return KeyboardInput.tecla7;}
    public static int getTecla8(){return KeyboardInput.tecla8;}

    //Setters
    public static void setTecla1(int tecla){KeyboardInput.tecla1 = tecla;}
    public static void setTecla2(int tecla){KeyboardInput.tecla2 = tecla;}
    public static void setTecla3(int tecla){KeyboardInput.tecla3 = tecla;}
    public static void setTecla4(int tecla){KeyboardInput.tecla4 = tecla;}
    public static void setTecla5(int tecla){KeyboardInput.tecla5 = tecla;}
    public static void setTecla6(int tecla){KeyboardInput.tecla6 = tecla;}
    public static void setTecla7(int tecla){KeyboardInput.tecla7 = tecla;}
    public static void setTecla8(int tecla){KeyboardInput.tecla8 = tecla;}

}
