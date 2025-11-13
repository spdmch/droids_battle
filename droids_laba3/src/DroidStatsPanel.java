import javax.swing.*;
import java.awt.*;

public class DroidStatsPanel extends JPanel {
    private Droid playerDroid;
    private Droid enemyDroid;

    public DroidStatsPanel(Droid playerDroid, Droid enemyDroid) {
        this.playerDroid = playerDroid;
        this.enemyDroid = enemyDroid;
        setPreferredSize(new Dimension(1600, 120));
        setBackground(new Color(15, 15, 30));
    }

    public void updateDroids(Droid playerDroid, Droid enemyDroid) {
        this.playerDroid = playerDroid;
        this.enemyDroid = enemyDroid;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int panelWidth = getWidth();

        // Панель гравця (ліворуч)
        drawPlayerStats(g2d, 20, 10, playerDroid);

        // VS у центрі
        g2d.setColor(Color.YELLOW);
        g2d.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics fm = g2d.getFontMetrics();
        String vs = "VS";
        int vsWidth = fm.stringWidth(vs);
        g2d.drawString(vs, (panelWidth - vsWidth) / 2, 65);

        // Панель противника (праворуч)
        drawEnemyStats(g2d, panelWidth - 520, 10, enemyDroid);
    }

    private void drawPlayerStats(Graphics2D g2d, int x, int y, Droid droid) {
        // Фон панелі
        g2d.setColor(new Color(30, 60, 120, 200));
        g2d.fillRoundRect(x, y, 500, 80, 15, 15);
        g2d.setColor(new Color(100, 150, 255));
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRoundRect(x, y, 500, 80, 15, 15);

        // Ім'я
        g2d.setColor(Color.CYAN);
        g2d.setFont(new Font("Arial", Font.BOLD, 18));
        g2d.drawString(droid.getName(), x + 10, y + 25);

        // Здоров'я
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.drawString("Здоров'я:", x + 10, y + 45);

        drawDetailedHealthBar(g2d, x + 10, y + 50, 250, droid.getHealth(), droid.getMaxHealth());

        // Урон та броня
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Урон: " + droid.getDamage(), x + 280, y + 40);
        g2d.drawString("Броня: " + droid.getArmor(), x + 280, y + 65);
    }

    private void drawEnemyStats(Graphics2D g2d, int x, int y, Droid droid) {
        // Фон панелі
        g2d.setColor(new Color(120, 30, 30, 200));
        g2d.fillRoundRect(x, y, 500, 80, 15, 15);
        g2d.setColor(new Color(255, 100, 100));
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRoundRect(x, y, 500, 80, 15, 15);

        // Ім'я
        g2d.setColor(Color.ORANGE);
        g2d.setFont(new Font("Arial", Font.BOLD, 18));
        g2d.drawString(droid.getName(), x + 10, y + 25);

        // Здоров'я
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.drawString("Здоров'я:", x + 10, y + 45);

        drawDetailedHealthBar(g2d, x + 10, y + 50, 250, droid.getHealth(), droid.getMaxHealth());

        // Урон та броня
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Урон: " + droid.getDamage(), x + 280, y + 40);
        g2d.drawString("Броня: " + droid.getArmor(), x + 280, y + 65);
    }

    private void drawDetailedHealthBar(Graphics2D g2d, int x, int y, int width, int currentHealth, int maxHealth) {
        // Тло
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(x, y, width, 25);

        // Рамка
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRect(x, y, width, 25);

        // Відсоток здоров'я
        float healthPercent = Math.max(0, (float) currentHealth / maxHealth);

        // Колір залежно від здоров'я
        Color healthColor;
        if (healthPercent > 0.6) {
            healthColor = new Color(0, 220, 0);
        } else if (healthPercent > 0.3) {
            healthColor = new Color(255, 165, 0);
        } else {
            healthColor = new Color(220, 0, 0);
        }

        // Заповнення
        g2d.setColor(healthColor);
        g2d.fillRect(x, y, (int) (width * healthPercent), 25);

        // Текст з цифрами
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        String healthText = currentHealth + " / " + maxHealth;
        FontMetrics fm = g2d.getFontMetrics();
        int textX = x + (width - fm.stringWidth(healthText)) / 2;
        g2d.drawString(healthText, textX, y + 18);
    }
}