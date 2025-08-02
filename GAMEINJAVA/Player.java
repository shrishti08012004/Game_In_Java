import javax.swing.*;
import java.awt.*;

public class Player {
    int x, y, width, height;
    Image image;

    public Player() {
        x = 50;
        y = 450;
        width = 100;
        height = 100;
        image = new ImageIcon(getClass().getResource("player.gif")).getImage();
    }

    public void draw(Graphics g) {
        g.drawImage(image, x, y, width, height, null);
    }

    public void moveRight() {
        if (x < 700) {
            x += 20;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
