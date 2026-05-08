package game.interfaces;

public interface Targetable {

    String getName();

    boolean isAlive();

    default boolean canBeTargeted() {
        return isAlive();
    }

    default String getTargetDisplay() {
        return getName() + (isAlive() ? " [ALIVE]" : " [DEFEATED]");
    }
}