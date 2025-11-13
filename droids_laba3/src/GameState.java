import javax.swing.Timer;
import java.awt.Color;
import java.util.Random;

public class GameState {
    private Droid playerDroid;
    private Droid enemyDroid;
    private String gameStatus;
    private boolean gameOver;
    private boolean playerCanAttack;
    private int attackCooldown;
    private Projectile playerProjectile;
    private Projectile enemyProjectile;
    private int enemyAttackTimer;
    private boolean playerBlocking;
    private int blockCooldown;
    private boolean blockAvailable;
    private int shieldAnimationTimer;
    private Random random;

    public GameState(Droid playerDroid, Droid enemyDroid) {
        this.playerDroid = playerDroid;
        this.enemyDroid = enemyDroid;
        this.random = new Random();
        this.gameStatus = "Гра почалася! ПРОБІЛ - атака, SHIFT - блок";
        this.gameOver = false;
        this.playerCanAttack = true;
        this.attackCooldown = 0;
        this.enemyAttackTimer = 0;
        this.playerBlocking = false;
        this.blockAvailable = true;
        this.blockCooldown = 0;
        this.shieldAnimationTimer = 0;
    }

    public void update() {
        if (gameOver) return;

        if (attackCooldown > 0) {
            attackCooldown--;
            if (attackCooldown == 0) playerCanAttack = true;
        }

        if (blockCooldown > 0) {
            blockCooldown--;
            if (blockCooldown == 0) blockAvailable = true;
        }

        if (shieldAnimationTimer > 0) shieldAnimationTimer--;
        if (enemyAttackTimer > 0) enemyAttackTimer--;

        if (playerProjectile != null) {
            playerProjectile.update();
            if (playerProjectile.hasHit()) playerProjectile = null;
        }

        if (enemyProjectile != null) {
            enemyProjectile.update();
            if (enemyProjectile.hasHit()) enemyProjectile = null;
        }

        if (enemyAttackTimer == 0 && playerCanAttack &&
                enemyDroid.isAlive() && playerDroid.isAlive()) {
            if (random.nextDouble() < 0.4) {
                performEnemyAttack();
                enemyAttackTimer = 30;
            }
        }
    }

    public void performPlayerAttack() {
        if (!playerCanAttack || gameOver || !enemyDroid.isAlive()) return;

        playerCanAttack = false;
        attackCooldown = 25;

        // Отримуємо урон який користувач обрав
        final int playerBaseDamage = playerDroid.getDamage();
        final int randomVariation = random.nextInt(8) - 2;
        final int totalDamage = Math.max(3, playerBaseDamage + randomVariation);

        playerProjectile = new Projectile(220, 300, 750, 300, Color.CYAN, totalDamage, 15);
        gameStatus = "Ви атакуєте! Урон: " + totalDamage;

        // Відкладаємо нанесення урону на 1.5 секунди (поки летить снаряд)
        Timer hitTimer = new Timer(1500, event -> {
            if (enemyDroid.isAlive()) {
                // Броня противника зменшує урон
                int enemyArmor = enemyDroid.getArmor();
                int armorReduction = enemyArmor > 0 ? random.nextInt(enemyArmor + 1) : 0;
                int finalDamage = Math.max(1, totalDamage - armorReduction);

                int oldHealth = enemyDroid.getHealth();

                // ПРЯМЕ зменшення здоров'я через setHealth
                int newHealthValue = oldHealth - finalDamage;
                enemyDroid.setHealth(newHealthValue);

                int newHealth = enemyDroid.getHealth();

                if (playerProjectile != null) {
                    playerProjectile.setHit(true);
                }

                gameStatus = "ПОПАДАННЯ! Урон: " + finalDamage + " | Було HP: " + oldHealth + " → Стало HP: " + newHealth;

                if (!enemyDroid.isAlive()) {
                    gameStatus = "ВИ ПЕРЕМОГЛИ! Противник знищений!";
                    gameOver = true;
                }
            }
        });
        hitTimer.setRepeats(false);
        hitTimer.start();
    }

    private void performEnemyAttack() {
        if (gameOver) return;

        int damage = enemyDroid.attack();
        enemyProjectile = new Projectile(750, 300, 220, 300, Color.RED, damage, 15);
        gameStatus = "Противник атакує!";

        Timer hitTimer = new Timer(1500, e -> {
            if (enemyProjectile != null) {
                int actualDamage = Math.max(1, damage - random.nextInt(playerDroid.getArmor() + 1));

                if (playerBlocking) {
                    actualDamage = actualDamage / 3;
                    gameStatus = "БЛОК! Урон зменшено до: " + actualDamage;
                    shieldAnimationTimer = 20;
                } else {
                    gameStatus = "Ви отримали урон: " + actualDamage;
                }

                playerDroid.takeDamage(actualDamage);
                enemyProjectile.setHit(true);

                if (!playerDroid.isAlive()) {
                    gameStatus = "ВИ ПРОГРАЛИ!";
                    gameOver = true;
                }
            }
        });
        hitTimer.setRepeats(false);
        hitTimer.start();
    }

    public void activateBlock() {
        playerBlocking = true;
        blockAvailable = false;
        shieldAnimationTimer = 30;
        gameStatus = "Блокування активовано!";
    }

    public void deactivateBlock() {
        if (playerBlocking) {
            playerBlocking = false;
            blockCooldown = 20;
            gameStatus = "Блок завершено. Перезарядка...";
        }
    }

    public Droid getPlayerDroid() { return playerDroid; }
    public Droid getEnemyDroid() { return enemyDroid; }
    public String getGameStatus() { return gameStatus; }
    public boolean isGameOver() { return gameOver; }
    public boolean canPlayerAttack() { return playerCanAttack; }
    public int getAttackCooldown() { return attackCooldown; }
    public boolean canBlock() { return blockAvailable; }
    public int getBlockCooldown() { return blockCooldown; }
    public boolean isPlayerBlocking() { return playerBlocking; }
    public int getShieldAnimationTimer() { return shieldAnimationTimer; }
    public Projectile getPlayerProjectile() { return playerProjectile; }
    public Projectile getEnemyProjectile() { return enemyProjectile; }
}