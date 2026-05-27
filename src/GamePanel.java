import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;

public class GamePanel extends JPanel {
    public static final int CELL_SIZE = 60;
    public static final int BOARD_X = 60;
    public static final int BOARD_Y = 90;

    private GameFrame frame;
    private GameModel model;
    private GameController controller;
    private GameLogic logic;

    private boolean isAnimating;
    private ArrayList<Position> removingCandies;
    private float animationScale;

    private Color[] candyColors = {
            new Color(240, 70, 70),
            new Color(70, 130, 240),
            new Color(70, 200, 90),
            new Color(245, 210, 60),
            new Color(170, 80, 220),
            new Color(255, 140, 50)
    };

    public GamePanel(GameFrame frame, GameModel model, GameLogic logic) {
        this.frame = frame;
        this.model = model;
        this.logic = logic;
        this.isAnimating = false;
        this.removingCandies = new ArrayList<Position>();
        this.animationScale = 1.0f;

        setLayout(null);
        setBackground(new Color(250, 245, 255));

        controller = new GameController(model, this, logic);
        addMouseListener(controller);

        JButton menuButton = new JButton("Menu");
        menuButton.setBounds(30, 620, 100, 35);
        add(menuButton);

        JButton restartButton = new JButton("Restart");
        restartButton.setBounds(240, 620, 100, 35);
        add(restartButton);

        JButton saveButton = new JButton("Save");
        saveButton.setBounds(450, 620, 100, 35);
        add(saveButton);

        menuButton.addActionListener(e -> {
            GameState.save(model);
            frame.showMenu();
        });

        restartButton.addActionListener(e -> {
            logic.prepareNewGame(model);
            repaint();
        });

        saveButton.addActionListener(e -> {
            GameState.save(model);
            JOptionPane.showMessageDialog(this, "Game saved!");
        });
    }

    public boolean isAnimating() {
        return isAnimating;
    }

    public void animateRemove(ArrayList<Position> matches) {
        isAnimating = true;
        removingCandies.clear();
        removingCandies.addAll(matches);
        animationScale = 1.0f;

        Timer timer = new Timer(40, null);

        timer.addActionListener(e -> {
            animationScale -= 0.12f;

            if (animationScale <= 0.1f) {
                timer.stop();
                removingCandies.clear();
                animationScale = 1.0f;
                controller.finishRemoving(matches);
            }

            repaint();
        });

        timer.start();
    }

    public void finishAnimation() {
        isAnimating = false;
        animationScale = 1.0f;
        GameState.save(model);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawHeader(g);
        drawBoard(g);
        drawCandies(g);
        drawGameStatus(g);
    }

    private void drawHeader(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 28));
        g.setColor(new Color(220, 60, 120));
        g.drawString("Candy Crush", 30, 40);

        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.setColor(Color.DARK_GRAY);
        g.drawString("Score: " + model.getScore(), 350, 35);
        g.drawString("Moves: " + model.getMoves(), 350, 60);
    }

    private void drawBoard(Graphics g) {
        g.setColor(new Color(230, 210, 240));
        g.fillRoundRect(BOARD_X - 10, BOARD_Y - 10,
                Board.SIZE * CELL_SIZE + 20,
                Board.SIZE * CELL_SIZE + 20,
                20, 20);

        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                int x = BOARD_X + col * CELL_SIZE;
                int y = BOARD_Y + row * CELL_SIZE;

                g.setColor(Color.WHITE);
                g.fillRect(x, y, CELL_SIZE, CELL_SIZE);

                g.setColor(new Color(210, 190, 220));
                g.drawRect(x, y, CELL_SIZE, CELL_SIZE);
            }
        }

        Position selected = model.getSelectedPosition();
        if (selected != null) {
            g.setColor(Color.BLACK);
            int x = BOARD_X + selected.getCol() * CELL_SIZE;
            int y = BOARD_Y + selected.getRow() * CELL_SIZE;
            g.drawRect(x, y, CELL_SIZE, CELL_SIZE);
            g.drawRect(x + 1, y + 1, CELL_SIZE - 2, CELL_SIZE - 2);
        }
    }

    private void drawCandies(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        Board board = model.getBoard();

        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                int type = board.getCandy(row, col);

                if (type == Board.EMPTY) {
                    continue;
                }

                int x = BOARD_X + col * CELL_SIZE;
                int y = BOARD_Y + row * CELL_SIZE;

                if (isRemoving(row, col)) {
                    drawCandy(g2, x, y, type, animationScale);
                } else {
                    drawCandy(g2, x, y, type, 1.0f);
                }
            }
        }
    }

    private boolean isRemoving(int row, int col) {
        for (Position p : removingCandies) {
            if (p.getRow() == row && p.getCol() == col) {
                return true;
            }
        }
        return false;
    }

    private void drawCandy(Graphics2D g2, int x, int y, int type, float scale) {
        Graphics2D temp = (Graphics2D) g2.create();

        float alpha = scale;
        if (alpha < 0.1f) {
            alpha = 0.1f;
        }

        temp.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));

        int candySize = (int) (CELL_SIZE * 0.72 * scale);
        int offset = (CELL_SIZE - candySize) / 2;

        temp.setColor(candyColors[type]);
        temp.fillOval(x + offset, y + offset, candySize, candySize);

        temp.setColor(Color.WHITE);
        temp.fillOval(x + offset + candySize / 5,
                y + offset + candySize / 5,
                candySize / 4,
                candySize / 4);

        temp.setColor(Color.DARK_GRAY);
        temp.drawOval(x + offset, y + offset, candySize, candySize);
        temp.dispose();
    }

    private void drawGameStatus(Graphics g) {
        if (model.isGameOver()) {
            g.setColor(new Color(0, 0, 0, 160));
            g.fillRect(0, 0, getWidth(), getHeight());

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 42));
            g.drawString("GAME OVER", 170, 300);

            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Final Score: " + model.getScore(), 210, 345);
        }
    }
}
