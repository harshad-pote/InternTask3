import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SnakeGame extends JFrame {

    public SnakeGame() {
        this.add(new GamePanel());
        this.setTitle("Java Snake");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack();
        this.setVisible(true);
        this.setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new SnakeGame();
    }
}

class GamePanel extends JPanel implements ActionListener {
    static final int SIZE = 600;
    static final int UNIT = 25;
    final int x[] = new int[SIZE * SIZE / UNIT];
    final int y[] = new int[SIZE * SIZE / UNIT];
    
    int bodyParts = 5;
    int appleX, appleY;
    char direction = 'R';
    boolean running = false;
    Timer timer;

    GamePanel() {
        this.setPreferredSize(new Dimension(SIZE, SIZE));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                switch(e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> { if(direction != 'R') direction = 'L'; }
                    case KeyEvent.VK_RIGHT -> { if(direction != 'L') direction = 'R'; }
                    case KeyEvent.VK_UP -> { if(direction != 'D') direction = 'U'; }
                    case KeyEvent.VK_DOWN -> { if(direction != 'U') direction = 'D'; }
                }
            }
        });
        startGame();
    }

    public void startGame() {
        spawnApple();
        running = true;
        timer = new Timer(80, this);
        timer.start();
    }

    public void spawnApple() {
        appleX = new Random().nextInt(SIZE / UNIT) * UNIT;
        appleY = new Random().nextInt(SIZE / UNIT) * UNIT;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (running) {
            g.setColor(Color.RED);
            g.fillOval(appleX, appleY, UNIT, UNIT);
            
            for (int i = 0; i < bodyParts; i++) {
                g.setColor(i == 0 ? Color.GREEN : new Color(40, 150, 0));
                g.fillRect(x[i], y[i], UNIT, UNIT);
            }
        } else {
            g.setColor(Color.WHITE);
            g.drawString("Game Over! Score: " + (bodyParts-5), SIZE/2 - 50, SIZE/2);
        }
    }

    public void move() {
        for (int i = bodyParts; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }
        if(direction == 'U') y[0] -= UNIT;
        if(direction == 'D') y[0] += UNIT;
        if(direction == 'L') x[0] -= UNIT;
        if(direction == 'R') x[0] += UNIT;
    }

    public void checkCollision() {
        // Wall collisions
        if (x[0] < 0 || x[0] >= SIZE || y[0] < 0 || y[0] >= SIZE) running = false;
        // Body collisions
        for (int i = bodyParts; i > 0; i--) {
            if (x[0] == x[i] && y[0] == y[i]) running = false;
        }
        if (!running) timer.stop();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            if (x[0] == appleX && y[0] == appleY) {
                bodyParts++;
                spawnApple();
            }
            checkCollision();
        }
        repaint();
    }
}
