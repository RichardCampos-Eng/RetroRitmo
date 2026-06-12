package retro_ritmo;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Menu {
    public Rectangle playButton = new Rectangle(380, 200, 220, 50);
    public Rectangle playMulButton = new Rectangle(350, 300, 280, 50);
    public Rectangle addButton = new Rectangle(420, 400, 150, 50);
    public Rectangle settingsButton = new Rectangle(420, 500, 150, 50);
    public Rectangle quitButton = new Rectangle(420, 600, 150, 50);

    public void render(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        Font fnt0 = new Font("Comic Sans Ms", Font.BOLD |  Font.ITALIC, 50);
        g.setFont(fnt0);
        g.setColor(Color.cyan);
        g.drawString("RETRO RITMO", 300,150);

        Font fnt1 = new Font("Comic Sans Ms", Font.BOLD, 30);
        g.setFont(fnt1);
        g2d.setColor(Color.yellow);
        g.drawString("SOLITARIO", playButton.x + 20, playButton.y + 35);
        g2d.draw(playButton);
        g.drawString("MULTIJUGADOR", playMulButton.x + 15, playMulButton.y + 35);
        g2d.draw(playMulButton);
        g.drawString("CARGAR", addButton.x + 17, addButton.y + 35);
        g2d.draw(addButton);
        g.drawString("AJUSTES", settingsButton.x + 2, settingsButton.y + 35);
        g2d.draw(settingsButton);
        g.drawString("SALIR", quitButton.x + 25, quitButton.y + 35);
        g2d.draw(quitButton);
    }
}
