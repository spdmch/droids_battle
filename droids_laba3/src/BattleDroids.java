import javax.swing.*;
import java.awt.*;

public class BattleDroids extends JFrame {
    public BattleDroids() {
        setTitle("Битва дроїдів");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(new StartPanel(this));
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BattleDroids());
    }

    public void startGame(Droid playerDroid, Droid enemyDroid) {
        getContentPane().removeAll();
        add(new GamePanel(playerDroid, enemyDroid, this));
        revalidate();
        repaint();
    }

    public void returnToMenu() {
        getContentPane().removeAll();
        add(new StartPanel(this));
        revalidate();
        repaint();
    }
}
