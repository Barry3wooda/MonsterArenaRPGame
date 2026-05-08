package game.interfaces;

public interface Healable {

    void restore(int amount);

    int getMaxHealth();

    default boolean needsHealing() {
        return getCurrentHealth() < getMaxHealth();
    }

    int getCurrentHealth();

    default void healToFull() {
        if (needsHealing()) {
            restore(getMaxHealth() - getCurrentHealth());
        }
    }
}