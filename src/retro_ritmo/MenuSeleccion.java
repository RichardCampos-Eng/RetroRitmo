package retro_ritmo;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class MenuSeleccion {
    public Rectangle song1 = new Rectangle(5, 150, 700, 80);
    public Rectangle song2 = new Rectangle(5, 260, 700, 80);
    public Rectangle song3 = new Rectangle(5, 370, 700, 80);
    public Rectangle regresar = new Rectangle(700, 575, 205, 50);

    public void render(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        Font fnt0 = new Font("Comic Sans Ms", Font.BOLD |  Font.ITALIC, 50);
        g.setFont(fnt0);
        g.setColor(Color.magenta);
        g.drawString("TRACK LIST", 5,100);

        Font fnt1 = new Font("Comic Sans Ms", Font.BOLD, 25);
        g.setFont(fnt1);
        g2d.setColor(Color.green);
        g.drawString("Canción:", song1.x + 20, song1.y + 25);
        g.drawString("WestSide Gunn - Whoopy prod. King JVY B", song1.x + 120, song1.y + 25);
        g.drawString("Duración:", song1.x + 20, song1.y + 65);
        g.drawString("1 min 13 seg", song1.x + 140, song1.y + 65);

        g2d.draw(song1);
        g.drawString("Canción:", song2.x + 20, song2.y + 25);
        g.drawString("d4vd - Feel It", song2.x + 120, song2.y + 25);
        g.drawString("Duración:", song2.x + 20, song2.y + 65);
        g.drawString("2 min 37 seg:", song2.x + 140, song2.y + 65);

        g2d.draw(song2);
        g.drawString("Canción:", song3.x + 20, song3.y + 25);
        g.drawString("Tame Impala - Elephant", song3.x + 120, song3.y + 25);
        g.drawString("Duración:", song3.x + 20, song3.y + 65);
        g.drawString("3 min 32 seg:", song3.x + 140, song3.y + 65);

        g2d.draw(song3);
        g.drawString("REGRESAR", regresar.x + 35, regresar.y + 35);
        g2d.draw(regresar);
    }
}
