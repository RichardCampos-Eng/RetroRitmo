package retro_ritmo;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Ajustes {
    public Rectangle key1 = new Rectangle(125, 135, 300, 60);
    public Rectangle key2 = new Rectangle(125, 245, 300, 60);
    public Rectangle key3 = new Rectangle(125, 355, 300, 60);
    public Rectangle key4 = new Rectangle(125, 465, 300, 60);
    public Rectangle key5 = new Rectangle(670, 135, 300, 60);
    public Rectangle key6 = new Rectangle(670, 245, 300, 60);
    public Rectangle key7 = new Rectangle(670, 355, 300, 60);
    public Rectangle key8 = new Rectangle(670, 465, 300, 60);
    public Rectangle regresar = new Rectangle(700, 575, 205, 50);

    public void render(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        KeyboardInput keyboardInput = new KeyboardInput();

        Font fnt0 = new Font("Comic Sans Ms", Font.BOLD |  Font.ITALIC, 50);
        g.setFont(fnt0);
        g.setColor(Color.green);
        g.drawString("AJUSTES", 5,60);
        Font fnt2 = new Font("Comic Sans Ms", Font.ITALIC, 30);
        g.setFont(fnt2);
        g.setColor(Color.magenta);
        g.drawString("Jugador 1",5,115);
        g.drawString("Jugador 2",550,115);

        Font fnt1 = new Font("Comic Sans Ms", Font.BOLD, 25);
        g.setFont(fnt1);
        g2d.setColor(Color.white);

        //****************JUGADOR 1***************************************************+
        g.drawString("Tecla 1", 5, 175);
        if(Ventana.CTecla1 == Ventana.CambiandoTECLA1.NO) {
            g.drawString(KeyboardInput.getKeyDisplayText(KeyboardInput.getTecla1()), 275, 175);
        } else {
            g.drawString("Presiona una tecla...", 150, 175);
        }
        g2d.draw(key1);

        g.drawString("Tecla 2", 5, 285);
        if(Ventana.CTecla2 == Ventana.CambiandoTECLA2.NO) {
            g.drawString(KeyboardInput.getKeyDisplayText(KeyboardInput.getTecla2()), 275, 285);
        } else {
            g.drawString("Presiona una tecla...", 150, 285);
        }
        g2d.draw(key2);

        g.drawString("Tecla 3", 5, 395);
        if(Ventana.CTecla3 == Ventana.CambiandoTECLA3.NO) {
            g.drawString(KeyboardInput.getKeyDisplayText(KeyboardInput.getTecla3()), 275, 395);
        } else {
            g.drawString("Presiona una tecla...", 150, 395);
        }
        g2d.draw(key3);

        g.drawString("Tecla 4", 5, 505);
        if(Ventana.CTecla4 == Ventana.CambiandoTECLA4.NO) {
            g.drawString(KeyboardInput.getKeyDisplayText(KeyboardInput.getTecla4()), 275, 505);
        } else {
            g.drawString("Presiona una tecla...", 150, 505);
        }
        g2d.draw(key4);

        //*****************JUGADOR 2************************************************************
        g.drawString("Tecla 5", 550, 175);
        if(Ventana.CTecla5 == Ventana.CambiandoTECLA5.NO) {
            g.drawString(KeyboardInput.getKeyDisplayText(KeyboardInput.getTecla5()), 820, 175);
        } else {
            g.drawString("Presiona una tecla...", 695, 175);
        }
        g2d.draw(key5);

        g.drawString("Tecla 6", 550, 285);
        if(Ventana.CTecla6 == Ventana.CambiandoTECLA6.NO) {
            g.drawString(KeyboardInput.getKeyDisplayText(KeyboardInput.getTecla6()), 820, 285);
        } else {
            g.drawString("Presiona una tecla...", 695, 285);
        }
        g2d.draw(key6);

        g.drawString("Tecla 7", 550, 395);
        if(Ventana.CTecla7 == Ventana.CambiandoTECLA7.NO) {
            g.drawString(KeyboardInput.getKeyDisplayText(KeyboardInput.getTecla7()), 820, 395);
        } else {
            g.drawString("Presiona una tecla...", 695, 395);
        }
        g2d.draw(key7);

        g.drawString("Tecla 8", 550, 505);
        if(Ventana.CTecla8 == Ventana.CambiandoTECLA8.NO) {
            g.drawString(KeyboardInput.getKeyDisplayText(KeyboardInput.getTecla8()), 820, 505);
        } else {
            g.drawString("Presiona una tecla...", 695, 505);
        }
        g2d.draw(key8);

        g.drawString("REGRESAR", regresar.x + 35, regresar.y + 35);
        g2d.draw(regresar);
    }
}
