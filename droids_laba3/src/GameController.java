import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameController extends KeyAdapter {
    private GameState gameState;
    private GamePanel gamePanel;

    public GameController(GameState gameState, GamePanel gamePanel) {
        this.gameState = gameState;
        this.gamePanel = gamePanel;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (!gameState.isGameOver()) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameState.canPlayerAttack()) {
                gameState.performPlayerAttack();
            }
            if (e.getKeyCode() == KeyEvent.VK_SHIFT &&
                    gameState.canBlock() && !gameState.isPlayerBlocking()) {
                gameState.activateBlock();
            }
        } else {
            if (e.getKeyCode() == KeyEvent.VK_R) {
                gamePanel.returnToMenu();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
            gameState.deactivateBlock();
        }
    }
}