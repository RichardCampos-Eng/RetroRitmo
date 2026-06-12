package retro_ritmo;

import java.awt.*;

public class MultijugadorOpc {
    public Rectangle playLocalButton = new Rectangle(420, 300, 150, 50);
    public Rectangle OnlineButton = new Rectangle(420, 400, 150, 50);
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
        g.drawString("LOCAL", playLocalButton.x + 23, playLocalButton.y + 35);
        g2d.draw(playLocalButton);
        g.drawString("ONLINE", OnlineButton.x + 17, OnlineButton.y + 35);
        g2d.draw(OnlineButton);
        g.drawString("SALIR", quitButton.x + 25, quitButton.y + 35);
        g2d.draw(quitButton);
    }
}
