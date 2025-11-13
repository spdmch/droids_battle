import java.awt.*;

public class GameRender {
    private DroidRender droidRenderer;

    public GameRender() {
        this.droidRenderer = new DroidRender();
    }

    public void render(Graphics2D g2d, GameState state, int width, int height) {
        drawTitle(g2d, width);

        // Позиціонуємо дроїдів відносно ширини екрану
        int leftDroidX = width / 6;
        int rightDroidX = width * 5 / 6 - 140;
        int droidY = height / 3;

        droidRenderer.drawDroid(g2d, leftDroidX, droidY, state.getPlayerDroid(), true);

        if (state.isPlayerBlocking() || state.getShieldAnimationTimer() > 0) {
            droidRenderer.drawShield(g2d, leftDroidX + 70, droidY + 120, state.getShieldAnimationTimer());
        }

        droidRenderer.drawDroid(g2d, rightDroidX, droidY, state.getEnemyDroid(), false);

        if (state.getPlayerProjectile() != null) {
            state.getPlayerProjectile().draw(g2d);
        }

        if (state.getEnemyProjectile() != null) {
            state.getEnemyProjectile().draw(g2d);
        }

        drawGameStatus(g2d, state.getGameStatus(), height);

        if (!state.isGameOver()) {
            drawInstructions(g2d, state, height);
        } else {
            drawGameOver(g2d, state.getGameStatus(), width, height);
        }
    }
    private void drawTitle(Graphics2D g2d, int width) {
        g2d.setColor(Color.YELLOW);
        g2d.setFont(new Font("Verdana",  Font.BOLD, 48));
        FontMetrics fm = g2d.getFontMetrics();
        String title = "БИТВА ДРОЇДІВ";
        int titleWidth = fm.stringWidth(title);
        g2d.drawString(title, (width - titleWidth) / 2, 60);  // ← виправлено: ділимо на 2, а не на 6
    }

    private void drawGameStatus(Graphics2D g2d, String status, int height) {
        g2d.setColor(Color.YELLOW);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Статус: " + status, 30, height - 15);  // ← Статус тепер ВНИЗУ
    }

    private void drawInstructions(Graphics2D g2d, GameState state, int height) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 15));

        String attackInstruction = state.canPlayerAttack() ?
                "ПРОБІЛ - Атакувати" :
                "Перезарядка атаки... " + (state.getAttackCooldown() / 10 + 1) + "с";
        String blockInstruction = state.canBlock() ?
                "SHIFT - Блокувати" :
                "Перезарядка блоку... " + (state.getBlockCooldown() / 10 + 1) + "с";

        g2d.drawString(attackInstruction, 30, height - 100);  // ← стало -100 (вище)
        g2d.drawString(blockInstruction, 30, height - 75);    // ← стало -75 (вище)

        if (state.isPlayerBlocking()) {
            g2d.setColor(Color.CYAN);
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            g2d.drawString("БЛОК АКТИВНИЙ!", 30, height - 50);  // ← стало -50 (вище)
        }
    }

    private void drawGameOver(Graphics2D g2d, String message, int width, int height) {
        // Напівпрозоре затемнення
        g2d.setColor(new Color(0, 0, 0, 200));
        g2d.fillRect(0, 0, width, height);

        // Головне повідомлення
        g2d.setColor(Color.YELLOW);
        g2d.setFont(new Font("Arial", Font.BOLD, 64));
        FontMetrics fm = g2d.getFontMetrics();

        String mainMessage = message.contains("ПЕРЕМОГЛИ") ? "ВИ ПЕРЕМОГЛИ!" :
                message.contains("ПРОГРАЛИ") ? "ВИ ПРОГРАЛИ!" : message;

        int textWidth = fm.stringWidth(mainMessage);
        g2d.drawString(mainMessage, (width - textWidth) / 2, height / 2 - 50);

        // Додатковий текст
        if (message.contains("знищений")) {
            g2d.setFont(new Font("Arial", Font.PLAIN, 32));
            fm = g2d.getFontMetrics();
            String subMessage = "Противник знищений!";
            textWidth = fm.stringWidth(subMessage);
            g2d.setColor(Color.ORANGE);
            g2d.drawString(subMessage, (width - textWidth) / 2, height / 2 + 20);
        }

        // Інструкція для рестарту
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 28));
        String restartText = "Натисніть R для нової гри";
        fm = g2d.getFontMetrics();
        textWidth = fm.stringWidth(restartText);
        g2d.drawString(restartText, (width - textWidth) / 2, height / 2 + 100);
    }
}