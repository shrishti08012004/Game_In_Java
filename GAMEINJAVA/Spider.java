import javax.swing.*;
import java.awt.*;

public class Spider {
    int x, y, width, height;
    Image image;

    public Spider() {
        x = 100 + (int)(Math.random() * 600);
        y = 0;
        width = 80;
        height = 80;
        image = new ImageIcon(getClass().getResource("spider.gif")).getImage();
    }

    public void draw(Graphics g) {
        g.drawImage(image, x, y, width, height, null);
    }

    public void moveDown() {
        y += 10;
        if (y > 600) {
            y = 0;
            x = 100 + (int)(Math.random() * 600);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
