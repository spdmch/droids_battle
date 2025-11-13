import java.awt.*;

public class DroidRender {

    public void drawShield(Graphics2D g2d, int centerX, int centerY, int animTimer) {
        int alpha = animTimer > 0 ? Math.min(255, animTimer * 8) : 150;

        g2d.setColor(new Color(0, 255, 255, alpha));
        g2d.setStroke(new BasicStroke(4));

        int[] xPoints = {centerX, centerX + 40, centerX + 40, centerX, centerX - 40, centerX - 40};
        int[] yPoints = {centerY - 60, centerY - 30, centerY + 30, centerY + 60, centerY + 30, centerY - 30};

        g2d.drawPolygon(xPoints, yPoints, 6);
        g2d.setColor(new Color(0, 200, 255, alpha / 3));
        g2d.fillPolygon(xPoints, yPoints, 6);

        g2d.setColor(new Color(255, 255, 255, alpha));
        g2d.drawLine(centerX, centerY - 40, centerX, centerY + 40);
        g2d.drawLine(centerX - 30, centerY, centerX + 30, centerY);
    }

    public void drawDroid(Graphics2D g2d, int x, int y, Droid droid, boolean isPlayer) {
        Color mainColor = isPlayer ? new Color(50, 100, 200) : new Color(200, 50, 50);
        Color detailColor = isPlayer ? new Color(70, 120, 220) : new Color(220, 70, 70);
        Color headColor = isPlayer ? new Color(100, 150, 255) : new Color(255, 100, 100);
        Color armColor = isPlayer ? new Color(80, 130, 210) : new Color(210, 80, 80);

        drawBody(g2d, x, y, mainColor, detailColor);
        drawHead(g2d, x, y, headColor);
        drawAntenna(g2d, x, y);
        drawArms(g2d, x, y, armColor);
        drawLegs(g2d, x, y, armColor);
        drawInfo(g2d, x, y, droid);
    }

    private void drawBody(Graphics2D g2d, int x, int y, Color mainColor, Color detailColor) {
        g2d.setColor(mainColor);
        g2d.fillRoundRect(x, y, 140, 180, 20, 20);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRoundRect(x, y, 140, 180, 20, 20);

        g2d.setColor(detailColor);
        g2d.fillRect(x + 20, y + 40, 100, 20);
        g2d.fillRect(x + 20, y + 80, 100, 20);
        g2d.fillRect(x + 20, y + 120, 100, 20);
    }

    private void drawHead(Graphics2D g2d, int x, int y, Color headColor) {
        g2d.setColor(headColor);
        g2d.fillOval(x + 35, y - 40, 70, 60);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawOval(x + 35, y - 40, 70, 60);

        g2d.setColor(Color.YELLOW);
        g2d.fillOval(x + 50, y - 20, 12, 12);
        g2d.fillOval(x + 78, y - 20, 12, 12);
        g2d.setColor(Color.BLACK);
        g2d.fillOval(x + 54, y - 16, 4, 4);
        g2d.fillOval(x + 82, y - 16, 4, 4);
    }

    private void drawAntenna(Graphics2D g2d, int x, int y) {
        g2d.setColor(Color.GRAY);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(x + 70, y - 40, x + 70, y - 55);
        g2d.setColor(Color.RED);
        g2d.fillOval(x + 66, y - 60, 8, 8);
    }

    private void drawArms(Graphics2D g2d, int x, int y, Color armColor) {
        g2d.setColor(armColor);
        g2d.fillRoundRect(x - 20, y + 60, 15, 80, 10, 10);
        g2d.fillRoundRect(x + 145, y + 60, 15, 80, 10, 10);
    }

    private void drawLegs(Graphics2D g2d, int x, int y, Color armColor) {
        g2d.setColor(armColor);
        g2d.fillRoundRect(x + 30, y + 180, 30, 60, 10, 10);
        g2d.fillRoundRect(x + 80, y + 180, 30, 60, 10, 10);
    }

    private void drawInfo(Graphics2D g2d, int x, int y, Droid droid) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        FontMetrics fm = g2d.getFontMetrics();
        int nameWidth = fm.stringWidth(droid.getName());
        g2d.drawString(droid.getName(), x + 70 - nameWidth/2, y + 260);

        drawHealthBar(g2d, x, y + 270, 140, droid.getHealth(), droid.getMaxHealth());

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 11));
        g2d.drawString("HP: " + droid.getHealth() + "/" + droid.getMaxHealth(), x + 5, y + 300);
        g2d.drawString("DMG: " + droid.getDamage(), x + 5, y + 315);
        g2d.drawString("ARM: " + droid.getArmor(), x + 5, y + 330);
    }

    private void drawHealthBar(Graphics2D g2d, int x, int y, int width, int currentHealth, int maxHealth) {
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(x, y, width, 20);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRect(x, y, width, 20);

        float healthPercent = Math.max(0, (float) currentHealth / maxHealth);
        Color healthColor = healthPercent > 0.5 ? Color.GREEN :
                (healthPercent > 0.25 ? Color.ORANGE : Color.RED);

        g2d.setColor(healthColor);
        g2d.fillRect(x, y, (int) (width * healthPercent), 20);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 11));
        String healthText = currentHealth + "/" + maxHealth;
        FontMetrics fm = g2d.getFontMetrics();
        int textX = x + (width - fm.stringWidth(healthText)) / 2;
        g2d.drawString(healthText, textX, y + 14);
    }
}