import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    private GameState gameState;
    private GameRender renderer;
    private GameController controller;
    private BattleDroids mainFrame;
    private DroidStatsPanel statsPanel;

    public GamePanel(Droid playerDroid, Droid enemyDroid, BattleDroids mainFrame) {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1600, 1000));
        setBackground(new Color(20, 20, 40));

        this.mainFrame = mainFrame;
        this.gameState = new GameState(playerDroid, enemyDroid);
        this.renderer = new GameRender();
        this.controller = new GameController(gameState, this);

        // Панель статистики зверху
        statsPanel = new DroidStatsPanel(playerDroid, enemyDroid);
        add(statsPanel, BorderLayout.NORTH);

        // Ігрова панель
        JPanel gameArea = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                renderer.render(g2d, gameState, getWidth(), getHeight());
            }
        };
        gameArea.setPreferredSize(new Dimension(1600, 1000));
        gameArea.setBackground(new Color(20, 20, 40));
        gameArea.setFocusable(true);
        gameArea.addKeyListener(controller);
        add(gameArea, BorderLayout.CENTER);

        Timer gameTimer = new Timer(100, e -> {
            gameState.update();
            statsPanel.updateDroids(gameState.getPlayerDroid(), gameState.getEnemyDroid());
            repaint();
        });
        gameTimer.start();

        SwingUtilities.invokeLater(() -> gameArea.requestFocusInWindow());
    }

    public void returnToMenu() {
        mainFrame.returnToMenu();
    }
}