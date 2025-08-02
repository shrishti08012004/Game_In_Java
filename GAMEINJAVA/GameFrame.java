import javax.swing.JFrame;

public class GameFrame extends JFrame {
  public GameFrame() {
    setTitle("Escape the Spider!");
    setSize(800, 600);
    setResizable(false);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    add(new Board());
    setVisible(true);
  }

  public static void main(String[] args) {
    new GameFrame();
  }
}
