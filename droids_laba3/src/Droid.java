import java.util.Random;

public class Droid {
    private String name;
    private int maxHealth;
    private int currentHealth;
    private int damage;
    private int armor;
    private Random random;

    public Droid(String name, int maxHealth, int damage, int armor) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.damage = damage;
        this.armor = armor;
        this.random = new Random();
    }

    public int attack() {
        int baseDamage = damage + random.nextInt(8) - 2;
        return Math.max(3, baseDamage);
    }

    public void takeDamage(int damage) {
        currentHealth -= damage;
        if (currentHealth < 0) {
            currentHealth = 0;
        }
    }

    public void setHealth(int health) {
        this.currentHealth = health;
        if (this.currentHealth < 0) {
            this.currentHealth = 0;
        }
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return currentHealth;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getDamage() {
        return damage;
    }

    public int getArmor() {
        return armor;
    }

    public boolean isAlive() {
        return currentHealth > 0;
    }
}