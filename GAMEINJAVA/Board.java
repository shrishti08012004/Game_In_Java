import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Board extends JPanel implements ActionListener {
  Player player;
  ArrayList<Spider> spiders;
  Timer timer;
  Image background;
  boolean gameOver = false;
  boolean gameWin = false;
  JButton restartButton;

  public Board() {
    setLayout(null); // Allow manual button placement

    setFocusable(true);
    player = new Player();
    background = new ImageIcon(getClass().getResource("GameBg.jpg")).getImage();

    initSpiders();

    bindKeys();

    restartButton = new JButton("Restart");
    restartButton.setBounds(330, 360, 120, 40);
    restartButton.setVisible(false);
    restartButton.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        resetGame();
      }
    });
    add(restartButton);

    timer = new Timer(30, this);
    timer.start();
  }

  private void bindKeys() {
    getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("RIGHT"), "moveRight");
    getActionMap().put("moveRight", new AbstractAction() {
      public void actionPerformed(ActionEvent e) {
        if (!gameOver && !gameWin) {
          player.moveRight();
        }
      }
    });
  }

  private void initSpiders() {
    spiders = new ArrayList<>();
    for (int i = 0; i < 5; i++) {
      spiders.add(new Spider());
    }
  }

  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.drawImage(background, 0, 0, getWidth(), getHeight(), null);

    player.draw(g);
    for (Spider s : spiders) {
      s.draw(g);
    }

    if (gameOver) {
      g.setColor(Color.RED);
      g.setFont(new Font("Arial", Font.BOLD, 50));
      g.drawString("Game Over!", 280, 300);
      restartButton.setVisible(true);
      timer.stop();
      return;
    }

    if (gameWin) {
      g.setColor(Color.GREEN);
      g.setFont(new Font("Arial", Font.BOLD, 50));
      g.drawString("You Win!", 300, 300);
      restartButton.setVisible(true);
      timer.stop();
      return;
    }
  }

  public void actionPerformed(ActionEvent e) {
    for (Spider s : spiders) {
      s.moveDown();
      if (s.getBounds().intersects(player.getBounds())) {
        gameOver = true;
      }
    }

    if (player.x + player.width >= getWidth()) {
      gameWin = true;
    }

    repaint();
  }

  private void resetGame() {
    player = new Player();
    initSpiders();
    gameOver = false;
    gameWin = false;
    restartButton.setVisible(false);
    timer.start();
  }
}
