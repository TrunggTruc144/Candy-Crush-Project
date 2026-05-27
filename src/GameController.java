import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

public class GameController implements MouseListener {
    private GameModel model;
    private GamePanel panel;
    private GameLogic logic;

    public GameController(GameModel model, GamePanel panel, GameLogic logic) {
        this.model = model;
        this.panel = panel;
        this.logic = logic;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (panel.isAnimating() || model.isGameOver()) {
            return;
        }

        int mouseX = e.getX();
        int mouseY = e.getY();

        if (!isInsideBoard(mouseX, mouseY)) {
            return;
        }

        int col = (mouseX - GamePanel.BOARD_X) / GamePanel.CELL_SIZE;
        int row = (mouseY - GamePanel.BOARD_Y) / GamePanel.CELL_SIZE;
        Position clicked = new Position(row, col);

        handleCandySelection(clicked);
    }

    private boolean isInsideBoard(int mouseX, int mouseY) {
        return mouseX >= GamePanel.BOARD_X
                && mouseX < GamePanel.BOARD_X + Board.SIZE * GamePanel.CELL_SIZE
                && mouseY >= GamePanel.BOARD_Y
                && mouseY < GamePanel.BOARD_Y + Board.SIZE * GamePanel.CELL_SIZE;
    }

    private void handleCandySelection(Position clicked) {
        Position selected = model.getSelectedPosition();

        if (selected == null) {
            model.setSelectedPosition(clicked);
            panel.repaint();
            return;
        }

        if (selected.sameAs(clicked)) {
            model.setSelectedPosition(null);
            panel.repaint();
            return;
        }

        if (!logic.isNeighbor(selected, clicked)) {
            model.setSelectedPosition(clicked);
            panel.repaint();
            return;
        }

        handleSwap(selected, clicked);
    }

    private void handleSwap(Position first, Position second) {
        ArrayList<Position> matches = logic.processMove(model, first, second);
        model.setSelectedPosition(null);

        if (matches.isEmpty()) {
            panel.repaint();
        } else {
            panel.animateRemove(matches);
        }

        GameState.save(model);
    }

    public void finishRemoving(ArrayList<Position> matches) {
        logic.removeMatches(model, matches);
        ArrayList<Position> newMatches = logic.processCascade(model);

        if (!newMatches.isEmpty()) {
            panel.animateRemove(newMatches);
        } else {
            panel.finishAnimation();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }
}
