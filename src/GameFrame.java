import javax.swing.JFrame;

public class GameFrame extends JFrame {
    private GameLogic logic;

    public GameFrame() {
        logic = new GameLogic();

        setTitle("Candy Crush Game");
        setSize(600, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        showMenu();
        setVisible(true);
    }

    public void showMenu() {
        setContentPane(new MenuPanel(this));
        revalidate();
        repaint();
    }

    public void startNewGame() {
        GameModel model = new GameModel();
        logic.prepareNewGame(model);

        GamePanel panel = new GamePanel(this, model, logic);
        setContentPane(panel);
        revalidate();
        repaint();
        panel.requestFocusInWindow();
    }

    public void continueGame() {
        GameModel model = new GameModel();
        GameState.load(model);

        GamePanel panel = new GamePanel(this, model, logic);
        setContentPane(panel);
        revalidate();
        repaint();
        panel.requestFocusInWindow();
    }
}
