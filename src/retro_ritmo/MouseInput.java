package retro_ritmo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.LinkedList;

public class MouseInput implements MouseListener {
    private boolean Spam = false;
    private static int x, y;
    @Override
    public void mouseClicked(MouseEvent e) {
    }

    public void mousePressed(MouseEvent e) {
        int mx = e.getX();
        int my = e.getY();

        //MENU PRINCIPAL************************************************************
        //Boton play (menu de canciones)
        if(mx >= 380 && mx <= 600 && Ventana.Estado == Ventana.ESTADO.MENU) {
            if(my >= 200 && my <= 250) {
                //Boton de play presionado
                Spam = true;
                Ventana.Estado = Ventana.ESTADO.SELECCION;
            }
        }
        //Boton cargar (menu de canciones)
        if(mx >= 420 && mx <= 570 && Ventana.Estado == Ventana.ESTADO.MENU) {
            if (my >= 400 && my <= 450) {
                //Boton de play presionado
                Spam = true;
                Ventana.Estado = Ventana.ESTADO.CARGAR;
            }
        }
        //Boton ajuestes
        if(mx >= 420 && mx <= 570 && Ventana.Estado == Ventana.ESTADO.MENU) {
            if(my >= 500 && my <= 550) {
                Ventana.Estado = Ventana.ESTADO.AJUSTES;
            }
        }
        //Boton Multijugador
        if(mx >= 350 && mx <= 630 && Ventana.Estado == Ventana.ESTADO.MENU){
            if(my >= 300 && my <= 350) {
                Spam = true;
                Ventana.Estado = Ventana.ESTADO.MULTIJUGADOR;
            }
        }
        //MULTIJUGADOR**********************************************************************
        if(Ventana.Estado == Ventana.ESTADO.MULTIJUGADOR && Ventana.Multijugador == Ventana.MULTIJUGADOR.Ninguno){
            if(mx >= 420 && mx <= 570){
                if(my >= 300 && my <= 350 && !Spam) {
                    Spam = true;
                    Ventana.Multijugador = Ventana.MULTIJUGADOR.Local;
                }
                if(my >= 400 && my <= 450 && !Spam) {
                    Spam = true;
                    Ventana.Multijugador = Ventana.MULTIJUGADOR.Online;
                }
                if(my >= 600 && my <= 650 && !Spam) {
                    Spam = true;
                    Ventana.Multijugador = Ventana.MULTIJUGADOR.Ninguno;
                    Ventana.Estado = Ventana.ESTADO.MENU;
                }
            }
        }
        //MODO MULTIJUGADOR PAUSADO ************************************************************************
        if(mx >= 363 && mx <= 667 && Ventana.Estado == Ventana.ESTADO.JUEGO2 && Ventana.Pausa == Ventana.PAUSA.Activado) {
            if(my >= 407 && my <= 466) {
                //Botton de Resume
                Ventana.Pausa = Ventana.PAUSA.Desactivado;
            }
        }
        if(mx >= 269 && mx <= 752 && Ventana.Estado == Ventana.ESTADO.JUEGO2 && Ventana.Pausa == Ventana.PAUSA.Activado) {
            if(my >= 525 && my <= 584) {
                //Botton de Quit Game
                Ventana.Pausa = Ventana.PAUSA.Desactivado;
                Ventana.Estado = Ventana.ESTADO.MENU;
            }
        }
        if(mx >= 363 && mx <= 667 && Ventana.Estado == Ventana.ESTADO.JUEGO2 && Ventana.Puntuacion == Ventana.SCORE.Activado) {
            if(my >= 500 && my <= 580) {
                //Botton Salir
                Ventana.Puntuacion = Ventana.SCORE.Desactivado;
                Ventana.Estado = Ventana.ESTADO.MENU;
            }
        }
        //MULTIJUGADOR LOCAL CANCIONES JUGAR*****************************************************************
        if(!Spam) {
            //cancion 1
            if (mx >= 5 && mx <= 705 && Ventana.Estado == Ventana.ESTADO.MULTIJUGADOR
                    && Ventana.Multijugador == Ventana.MULTIJUGADOR.Local) {
                if (my >= 150 && my <= 230) {
                    Ventana.Estado = Ventana.ESTADO.JUEGO2;
                    Ventana.Cancion1 = Ventana.CANCION1.Activado;
                }
            }
            //cancion 2
            if (mx >= 5 && mx <= 705 && Ventana.Estado == Ventana.ESTADO.MULTIJUGADOR
                    && Ventana.Multijugador == Ventana.MULTIJUGADOR.Local) {
                if (my >= 260 && my <= 340) {
                    Ventana.Estado = Ventana.ESTADO.JUEGO2;
                    Ventana.Cancion2 = Ventana.CANCION2.Activado;

                }
            }
            //cancion 3
            if (mx >= 5 && mx <= 705 && Ventana.Estado == Ventana.ESTADO.MULTIJUGADOR
                    && Ventana.Multijugador == Ventana.MULTIJUGADOR.Local) {
                if (my >= 370 && my <= 440) {
                    Ventana.Estado = Ventana.ESTADO.JUEGO2;
                    Ventana.Cancion3 = Ventana.CANCION3.Activado;

                }
            }
            //Regresar al menu principal
            if (mx >= 700 && mx <= 905 && Ventana.Estado == Ventana.ESTADO.MULTIJUGADOR
                    && Ventana.Multijugador == Ventana.MULTIJUGADOR.Local) {
                if (my >= 575 && my <= 625) {
                    Ventana.Estado = Ventana.ESTADO.MENU;
                    Ventana.Multijugador = Ventana.MULTIJUGADOR.Ninguno;
                }
            }
        }
        //AJUSTES **************************************************************************
        //Modificar teclas en ajustes
        if(mx >= 125 && mx <= 425 && Ventana.Estado == Ventana.ESTADO.AJUSTES) {
            //Tecla 1
            if(my >= 135 && my <= 195 && Ventana.CTecla2 == Ventana.CambiandoTECLA2.NO
                    && Ventana.CTecla3 == Ventana.CambiandoTECLA3.NO
                    && Ventana.CTecla4 == Ventana.CambiandoTECLA4.NO
                    && Ventana.CTecla5 == Ventana.CambiandoTECLA5.NO
                    && Ventana.CTecla6 == Ventana.CambiandoTECLA6.NO
                    && Ventana.CTecla7 == Ventana.CambiandoTECLA7.NO
                    && Ventana.CTecla8 == Ventana.CambiandoTECLA8.NO) {
                Ventana.Ajustes = Ventana.AJUSTES.Activado;
                Ventana.CTecla1 = Ventana.CambiandoTECLA1.SI;
            }
            //Tecla 2
            if(my >= 245 && my <= 305 && Ventana.CTecla1 == Ventana.CambiandoTECLA1.NO
                    && Ventana.CTecla3 == Ventana.CambiandoTECLA3.NO
                    && Ventana.CTecla4 == Ventana.CambiandoTECLA4.NO
                    && Ventana.CTecla5 == Ventana.CambiandoTECLA5.NO
                    && Ventana.CTecla6 == Ventana.CambiandoTECLA6.NO
                    && Ventana.CTecla7 == Ventana.CambiandoTECLA7.NO
                    && Ventana.CTecla8 == Ventana.CambiandoTECLA8.NO) {
                Ventana.Ajustes = Ventana.AJUSTES.Activado;
                Ventana.CTecla2 = Ventana.CambiandoTECLA2.SI;
            }
            //Tecla 3
            if(my >= 355 && my <= 415 && Ventana.CTecla2 == Ventana.CambiandoTECLA2.NO
                    && Ventana.CTecla1 == Ventana.CambiandoTECLA1.NO
                    && Ventana.CTecla4 == Ventana.CambiandoTECLA4.NO
                    && Ventana.CTecla5 == Ventana.CambiandoTECLA5.NO
                    && Ventana.CTecla6 == Ventana.CambiandoTECLA6.NO
                    && Ventana.CTecla7 == Ventana.CambiandoTECLA7.NO
                    && Ventana.CTecla8 == Ventana.CambiandoTECLA8.NO) {
                Ventana.Ajustes = Ventana.AJUSTES.Activado;
                Ventana.CTecla3 = Ventana.CambiandoTECLA3.SI;
            }
            //Tecla 4
            if(my >= 465 && my <= 525 && Ventana.CTecla2 == Ventana.CambiandoTECLA2.NO
                    && Ventana.CTecla3 == Ventana.CambiandoTECLA3.NO
                    && Ventana.CTecla1 == Ventana.CambiandoTECLA1.NO
                    && Ventana.CTecla5 == Ventana.CambiandoTECLA5.NO
                    && Ventana.CTecla6 == Ventana.CambiandoTECLA6.NO
                    && Ventana.CTecla7 == Ventana.CambiandoTECLA7.NO
                    && Ventana.CTecla8 == Ventana.CambiandoTECLA8.NO) {
                Ventana.Ajustes = Ventana.AJUSTES.Activado;
                Ventana.CTecla4 = Ventana.CambiandoTECLA4.SI;
            }
        }

        if(mx >= 670 && mx <= 970 && Ventana.Estado == Ventana.ESTADO.AJUSTES) {
            //Tecla 5
            if(my >= 135 && my <= 195 && Ventana.CTecla1 == Ventana.CambiandoTECLA1.NO
                    && Ventana.CTecla2 == Ventana.CambiandoTECLA2.NO
                    && Ventana.CTecla3 == Ventana.CambiandoTECLA3.NO
                    && Ventana.CTecla4 == Ventana.CambiandoTECLA4.NO
                    && Ventana.CTecla6 == Ventana.CambiandoTECLA6.NO
                    && Ventana.CTecla7 == Ventana.CambiandoTECLA7.NO
                    && Ventana.CTecla8 == Ventana.CambiandoTECLA8.NO) {
                Ventana.Ajustes = Ventana.AJUSTES.Activado;
                Ventana.CTecla5 = Ventana.CambiandoTECLA5.SI;
            }
            //Tecla 6
            if(my >= 245 && my <= 305 && Ventana.CTecla1 == Ventana.CambiandoTECLA1.NO
                    && Ventana.CTecla2 == Ventana.CambiandoTECLA2.NO
                    && Ventana.CTecla3 == Ventana.CambiandoTECLA3.NO
                    && Ventana.CTecla4 == Ventana.CambiandoTECLA4.NO
                    && Ventana.CTecla5 == Ventana.CambiandoTECLA5.NO
                    && Ventana.CTecla7 == Ventana.CambiandoTECLA7.NO
                    && Ventana.CTecla8 == Ventana.CambiandoTECLA8.NO) {
                Ventana.Ajustes = Ventana.AJUSTES.Activado;
                Ventana.CTecla6 = Ventana.CambiandoTECLA6.SI;
            }
            //Tecla 7
            if(my >= 355 && my <= 415 && Ventana.CTecla1 == Ventana.CambiandoTECLA1.NO
                    && Ventana.CTecla2 == Ventana.CambiandoTECLA2.NO
                    && Ventana.CTecla3 == Ventana.CambiandoTECLA3.NO
                    && Ventana.CTecla4 == Ventana.CambiandoTECLA4.NO
                    && Ventana.CTecla5 == Ventana.CambiandoTECLA5.NO
                    && Ventana.CTecla6 == Ventana.CambiandoTECLA6.NO
                    && Ventana.CTecla8 == Ventana.CambiandoTECLA8.NO) {
                Ventana.Ajustes = Ventana.AJUSTES.Activado;
                Ventana.CTecla7 = Ventana.CambiandoTECLA7.SI;
            }
            //Tecla 8
            if(my >= 465 && my <= 525 && Ventana.CTecla1 == Ventana.CambiandoTECLA1.NO
                    && Ventana.CTecla2 == Ventana.CambiandoTECLA2.NO
                    && Ventana.CTecla3 == Ventana.CambiandoTECLA3.NO
                    && Ventana.CTecla4 == Ventana.CambiandoTECLA4.NO
                    && Ventana.CTecla5 == Ventana.CambiandoTECLA5.NO
                    && Ventana.CTecla6 == Ventana.CambiandoTECLA6.NO
                    && Ventana.CTecla7 == Ventana.CambiandoTECLA7.NO) {
                Ventana.Ajustes = Ventana.AJUSTES.Activado;
                Ventana.CTecla8 = Ventana.CambiandoTECLA8.SI;
            }
        }

        //Regresar al menu principal desde el de ajustes
        if(mx >= 700 && mx <= 905 && Ventana.Estado == Ventana.ESTADO.AJUSTES ) {
            if(my >= 575 && my <= 625
                    && Ventana.CTecla1 == Ventana.CambiandoTECLA1.NO
                    && Ventana.CTecla2 == Ventana.CambiandoTECLA2.NO
                    && Ventana.CTecla3 == Ventana.CambiandoTECLA3.NO
                    && Ventana.CTecla4 == Ventana.CambiandoTECLA4.NO
                    && Ventana.CTecla5 == Ventana.CambiandoTECLA5.NO
                    && Ventana.CTecla6 == Ventana.CambiandoTECLA6.NO
                    && Ventana.CTecla7 == Ventana.CambiandoTECLA7.NO
                    && Ventana.CTecla8 == Ventana.CambiandoTECLA8.NO) {
                Ventana.Estado = Ventana.ESTADO.MENU;
            }
        }

        //SALIR DEL JUEGO *****************************************************************
        if(mx >= 420 && mx <= 570 && Ventana.Estado == Ventana.ESTADO.MENU && Spam == false) {
            if(my >= 600 && my <= 650) {
                //Boton de quit presionado
                System.exit(1);
            }
        }

        //MENU CANCIONES JUGAR*****************************************************************
        //cancion 1
        if(!Spam) {
            if (mx >= 5 && mx <= 705 && Ventana.Estado == Ventana.ESTADO.SELECCION) {
                if (my >= 150 && my <= 230) {
                    Ventana.Estado = Ventana.ESTADO.JUEGO;
                    Ventana.Cancion1 = Ventana.CANCION1.Activado;
                }
            }
            //cancion 2
            if (mx >= 5 && mx <= 705 && Ventana.Estado == Ventana.ESTADO.SELECCION) {
                if (my >= 260 && my <= 340) {
                    Ventana.Estado = Ventana.ESTADO.JUEGO;
                    Ventana.Cancion2 = Ventana.CANCION2.Activado;

                }
            }
            //cancion 3
            if (mx >= 5 && mx <= 705 && Ventana.Estado == Ventana.ESTADO.SELECCION) {
                if (my >= 370 && my <= 440) {
                    Ventana.Estado = Ventana.ESTADO.JUEGO;
                    Ventana.Cancion3 = Ventana.CANCION3.Activado;

                }
            }
            //Regresar al menu principal desde el de canciones
            if (mx >= 700 && mx <= 905 && Ventana.Estado == Ventana.ESTADO.SELECCION) {
                if (my >= 575 && my <= 625) {
                    Ventana.Estado = Ventana.ESTADO.MENU;
                }
            }
        }
        //MENU CANCIONES CARGAR*****************************************************************
        //cancion 1
        if(!Spam) {
            if (mx >= 5 && mx <= 705 && Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Descactivado) {
                if (my >= 150 && my <= 230) {
                    Ventana.Cargar = Ventana.CARGAR.Activado;
                    Ventana.Cancion1 = Ventana.CANCION1.Activado;
                }
            }
            //cancion 2
            if (mx >= 5 && mx <= 705 && Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Descactivado) {
                if (my >= 260 && my <= 340) {
                    Ventana.Cargar = Ventana.CARGAR.Activado;
                    Ventana.Cancion2 = Ventana.CANCION2.Activado;

                }
            }
            //cancion 3
            if (mx >= 5 && mx <= 705 && Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Descactivado) {
                if (my >= 370 && my <= 440) {
                    Ventana.Cargar = Ventana.CARGAR.Activado;
                    Ventana.Cancion3 = Ventana.CANCION3.Activado;

                }
            }
            //Regresar al menu principal desde el de canciones
            if (mx >= 700 && mx <= 905 && Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Descactivado) {
                if (my >= 575 && my <= 625) {
                    Ventana.Estado = Ventana.ESTADO.MENU;
                }
            }
        }
        //MODO SOLITARIO PAUSADO ************************************************************************
        if(mx >= 363 && mx <= 667 && Ventana.Estado == Ventana.ESTADO.JUEGO && Ventana.Pausa == Ventana.PAUSA.Activado) {
            if(my >= 407 && my <= 466) {
                //Botton de Resume
                Ventana.Pausa = Ventana.PAUSA.Desactivado;
            }
        }
        if(mx >= 269 && mx <= 752 && Ventana.Estado == Ventana.ESTADO.JUEGO && Ventana.Pausa == Ventana.PAUSA.Activado) {
            if(my >= 525 && my <= 584) {
                //Botton de Quit Game
                Ventana.Pausa = Ventana.PAUSA.Desactivado;
                Ventana.Estado = Ventana.ESTADO.MENU;
            }
        }
        if(mx >= 363 && mx <= 667 && Ventana.Estado == Ventana.ESTADO.JUEGO && Ventana.Puntuacion == Ventana.SCORE.Activado) {
            if(my >= 500 && my <= 580) {
                //Botton Salir
                Ventana.Puntuacion = Ventana.SCORE.Desactivado;
                Ventana.Estado = Ventana.ESTADO.MENU;
            }
        }
        //MODO CARGAR PAUSADO ************************************************************************
        if(mx >= 363 && mx <= 667 && Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Pausa == Ventana.PAUSA.Activado) {
            if(my >= 407 && my <= 466) {
                //Botton de Resume
                Ventana.Pausa = Ventana.PAUSA.Desactivado;
            }
        }
        if(mx >= 269 && mx <= 752 && Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Pausa == Ventana.PAUSA.Activado) {
            if(my >= 525 && my <= 584) {
                //Botton de Quit Cargar
                Ventana.Pausa = Ventana.PAUSA.Desactivado;
                Ventana.Cargar = Ventana.CARGAR.Descactivado;
                Ventana.Estado = Ventana.ESTADO.MENU;
            }
        }
        if(mx >= 416 && mx <= 610 && Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Pausa == Ventana.PAUSA.Activado) {
            if(my >= 330 && my <= 380) {
                //Botton de Guardar Cargar
                Ventana.Guardar = Ventana.GUARDAR.Activado;
            }
        }
        // AÑANDIR NOTAS (CARGAR) ********************************************************************
        if (Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Activado
                && Ventana.Pausa == Ventana.PAUSA.Desactivado && !Spam){
            //ANADIR TECLA
            if (SwingUtilities.isLeftMouseButton(e)) {
                if (my >= 5 && my <= 50) {
                    //Añada tecla 1
                    if (mx >= 214 && mx <= 334) {
                        Spam = true;
                        Ventana.AnadirTecla1 = Ventana.AnadirTECLA1.Activado;
                    }
                    //Añada tecla 2
                    if (mx >= 375 && mx <= 490) {
                        Spam = true;
                        Ventana.AnadirTecla2 = Ventana.AnadirTECLA2.Activado;
                    }
                    //Añada tecla 3
                    if (mx >= 535 && mx <= 660) {
                        Spam = true;
                        Ventana.AnadirTecla3 = Ventana.AnadirTECLA3.Activado;
                    }
                    //Añada tecla 4
                    if (mx >= 695 && mx <= 825) {
                        Spam = true;
                        Ventana.AnadirTecla4 = Ventana.AnadirTECLA4.Activado;
                    }
                }
            }
            if (SwingUtilities.isRightMouseButton(e)) {
                Spam = true;
                Ventana.BorrarTecla = Ventana.BorrarTECLA.Activado;
                x=mx;
                y=my;
            }
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Activado
                && Ventana.Pausa == Ventana.PAUSA.Desactivado){
            Spam = false;
        }
        if(Ventana.Estado == Ventana.ESTADO.CARGAR && Ventana.Cargar == Ventana.CARGAR.Activado
                && Ventana.Pausa == Ventana.PAUSA.Activado && Ventana.Guardar == Ventana.GUARDAR.Activado) {
                //Botton de Guardar Cargar
                Ventana.Guardar = Ventana.GUARDAR.Desactivado;
        }
        if(Ventana.Estado == Ventana.ESTADO.MULTIJUGADOR || Ventana.Estado == Ventana.ESTADO.MENU
        || Ventana.Estado == Ventana.ESTADO.SELECCION || Ventana.Estado == Ventana.ESTADO.CARGAR){
            Spam = false;
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    public static int getX(){return x;}
    public static int getY(){return y;}
}