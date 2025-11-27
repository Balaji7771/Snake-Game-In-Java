import java.awt.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.awt.event.KeyEvent; 
import java.awt.event.KeyListener; 
import java.util.LinkedList; 
import javax.swing.*; 
 
public class SnakeGame extends JPanel implements ActionListener, KeyListener { 
    private final int TILE_SIZE = 20; 
    private final int GRID_WIDTH = 20; 
    private final int GRID_HEIGHT = 20; 
    private Timer timer; 
    private LinkedList<Point> snake; 
    private Point food; 
    private int direction; // 0: Up, 1: Down, 2: Left, 3: Right 
    private boolean isRunning; 
    private int score; 
 
    public SnakeGame() { 
        JFrame frame = new JFrame("Snake Game"); 
        frame.setSize(GRID_WIDTH * TILE_SIZE, GRID_HEIGHT * TILE_SIZE); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.add(this); 
        frame.addKeyListener(this); 
        frame.setVisible(true); 
 
        startGame(); 
    } 
 
    public void startGame() { 
        snake = new LinkedList<>(); 
        snake.add(new Point(5, 5)); // Initial snake position 
        spawnFood(); 
        direction = 3; // Initially moving right 
        isRunning = true; 
        score = 0; 
 
        timer = new Timer(100, this); 
        timer.start(); 
    } 
 
    private void spawnFood() { 
        food = new Point((int) (Math.random() * GRID_WIDTH), (int) (Math.random() * GRID_HEIGHT)); 
    } 
 
    @Override 
    public void actionPerformed(ActionEvent e) { 
        if (isRunning) { 
  
            moveSnake(); 
            checkCollision(); 
            repaint(); 
        } 
    } 
 
    private void moveSnake() { 
        Point head = snake.getFirst(); 
        Point newHead = new Point(head); 
 
        switch (direction) { 
            case 0 -> newHead.y--; // Up 
            case 1 -> newHead.y++; // Down 
            case 2 -> newHead.x--; // Left 
            case 3 -> newHead.x++; // Right 
        } 
 
        snake.addFirst(newHead); 
 
        if (newHead.equals(food)) { 
            score += 10; 
            spawnFood(); 
        } else { 
            snake.removeLast(); // Remove tail if no food is eaten 
        } 
    } 
 
    private void checkCollision() { 
        Point head = snake.getFirst(); 
 
        // Wall collision 
        if (head.x < 0 || head.x >= GRID_WIDTH || head.y < 0 || head.y >= GRID_HEIGHT) { 
            endGame(); 
        } 
 
        // Self-collision 
        for (int i = 1; i < snake.size(); i++) { 
            if (head.equals(snake.get(i))) { 
                endGame(); 
            } 
        } 
    } 
 
    private void endGame() { 
        isRunning = false; 
        timer.stop(); 
        JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score); 
    } 
 
    @Override 
    protected void paintComponent(Graphics g) { 
        super.paintComponent(g); 
 
        // Draw background 
  
        g.setColor(Color.BLACK); 
        g.fillRect(0, 0, getWidth(), getHeight()); 
 
        // Draw snake 
        g.setColor(Color.GREEN); 
        for (Point p : snake) { 
            g.fillRect(p.x * TILE_SIZE, p.y * TILE_SIZE, TILE_SIZE, TILE_SIZE); 
        } 
 
        // Draw food 
        g.setColor(Color.RED); 
        g.fillRect(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE); 
 
        // Draw score 
        g.setColor(Color.WHITE); 
        g.drawString("Score: " + score, 10, 20); 
    } 
 
    @Override 
    public void keyPressed(KeyEvent e) { 
        switch (e.getKeyCode()) { 
            case KeyEvent.VK_UP -> { if (direction != 1) direction = 0; } 
            case KeyEvent.VK_DOWN -> { if (direction != 0) direction = 1; } 
            case KeyEvent.VK_LEFT -> { if (direction != 3) direction = 2; } 
            case KeyEvent.VK_RIGHT -> { if (direction != 2) direction = 3; } 
        } 
    } 
 
    @Override 
    public void keyReleased(KeyEvent e) {} 
 
    @Override 
    public void keyTyped(KeyEvent e) {} 
 
    public static void main(String[] args) { 
        new SnakeGame(); 
    } 
} 
