import java.awt.*;

public class Projectile {
    private double x, y;
    private double startX, startY;
    private double targetX, targetY;
    private double vx, vy;
    private Color color;
    private boolean hit;
    private double progress;
    private int duration;
    private int elapsed;

    public Projectile(double startX, double startY, double targetX, double targetY,
                      Color color, int damage, int duration) {
        this.x = startX;
        this.y = startY;
        this.startX = startX;
        this.startY = startY;
        this.targetX = targetX;
        this.targetY = targetY;
        this.color = color;
        this.hit = false;
        this.progress = 0;
        this.duration = duration;
        this.elapsed = 0;
        this.vx = (targetX - startX) / duration;
        this.vy = (targetY - startY) / duration;
    }

    public void update() {
        elapsed++;
        x += vx;
        y += vy;
        progress = (double) elapsed / duration;

        if (progress >= 1.0) {
            hit = true;
        }
    }

    public void draw(Graphics2D g2d) {
        g2d.setColor(color);
        g2d.fillOval((int)x - 10, (int)y - 10, 20, 20);

        g2d.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 80));
        g2d.fillOval((int)x - 18, (int)y - 18, 36, 36);

        if (progress > 0.1) {
            double trailX = startX + (targetX - startX) * (progress - 0.1);
            double trailY = startY + (targetY - startY) * (progress - 0.1);
            g2d.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 50));
            g2d.setStroke(new BasicStroke(4));
            g2d.drawLine((int)trailX, (int)trailY, (int)x, (int)y);
        }
    }

    public boolean hasHit() {
        return hit;
    }

    public void setHit(boolean hit) {
        this.hit = hit;
    }
}