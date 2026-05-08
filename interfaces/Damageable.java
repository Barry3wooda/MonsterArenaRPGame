package game.interfaces;

public interface Damageable {

    void takeDamage(int amount);

    int getCurrentHealth();

    int getMaxHealth();

    boolean isAlive();
    String getName();

    default void displayDamageStatus() {
        System.out.println("HP: " + getCurrentHealth() + "/" + getMaxHealth() +
                " (" + (int)((double)getCurrentHealth() / getMaxHealth() * 100) + "%)");
    }
}