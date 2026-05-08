package game.exceptions;

public class WeaponBrokenException extends RuntimeException {

    private final String weaponName;
    private final int lastDurability;

    public WeaponBrokenException(String weaponName, int lastDurability) {
        super("Weapon \"" + weaponName + "\" is broken (durability reached 0) and cannot be used.");
        this.weaponName = weaponName;
        this.lastDurability = lastDurability;
    }

    public String getWeaponName()   { return weaponName; }
    public int getLastDurability()  { return lastDurability; }
}
