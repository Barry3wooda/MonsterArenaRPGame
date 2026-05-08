package game.entities;

import game.interfaces.Damageable;
import game.interfaces.Healable;
import game.interfaces.Targetable;
import game.items.Shield;
import game.weapons.Weapon;
import game.weapons.WoodenStick;
import game.items.Item;
import game.utils.Inventory;

import java.util.List;

public class Player extends Entity implements Damageable , Healable , Targetable {
    private int level;
    private int experience;
    private int damageBoostActive;

    private Weapon currentWeapon;
    private final Inventory inventory;

    public Player(String name){
        super(name , 100); // Players start with 100 HP
        this.level = 1;
        this.experience = 0;
        this.currentWeapon = new WoodenStick(); // Start with WoodenStick
        this.inventory = new Inventory(6);
        this.damageBoostActive = 0;
    }
    public int getLevel(){
        return level;
    }
    public int getExperience(){
        return experience;
    }
    public Weapon getCurrentWeapon(){
        return currentWeapon;
    }
    public Inventory getInventory(){
        return inventory;
    }


    public void useItem(int itemIndex){
        List<Item> items = inventory.getAllItems();

        if(itemIndex < 0 || itemIndex >= items.size()){
            System.out.println(" Invalid item selection!");
            return;
        }
        Item item = items.get(itemIndex);

        if(item.isUsedUp()){
            System.out.println(" " + item.getName() + " has already been used!");
            return;
        }
        item.use(this);

        if(item.isConsumable() && item.isUsedUp()){
            inventory.removeItem(item);
        }
    }

    public void equipWeapon(Weapon weapon) {
        if (currentWeapon != null && !currentWeapon.equals(new WoodenStick())){
            System.out.println(" Unequipping " + currentWeapon.getName());
        }
        this.currentWeapon = weapon;
        System.out.println(" Equipped " + weapon.getName() + "!");
    }

    public void activateDamageBooster(int amount){
        this.damageBoostActive = amount;
    }

    @Override
    public void takeDamage(int damage){
        int actualDamage = damage;
        List<Shield> shields = inventory.getItemsOfType(Shield.class);
        for(Shield shield : shields){
            if(shield.isActive()){
                actualDamage = shield.absorbDamage(actualDamage);
                break;
            }
        }
        if(actualDamage < damage){
            System.out.println(getName() + " takes " + actualDamage + " damage (blocked " + (damage - actualDamage) + ")!");
        }else{
            System.out.println(getName() + " takes " + actualDamage + " damage!");
        }
        setHealth(getHealth() - actualDamage);
        if (!isAlive()){
            System.out.println(getName() + " has fallen!");
        }
    }

    @Override
    public int getCurrentHealth(){
        return getHealth();
    }

    @Override
    public void restore(int amount){
        if(amount <= 0 ) return;
        int oldHealth = getHealth();
        int newHealth = Math.min(getHealth()+amount , getMaxHealth());
        setHealth(newHealth);

        int actualHealing = newHealth - oldHealth;
        if(actualHealing > 0){
            System.out.println(" " + getName() + " restored " + actualHealing + " HP!");
        }
    }

    @Override
    public void displayStatus(){
        System.out.println("\n╔═══ " + getName() + " (Level " + level + ") ═══");
        System.out.println("║ ️  HP: " + getHealth() + "/" + getMaxHealth());
        System.out.println("║   XP: " + experience);
        System.out.println("║   Weapon: " + currentWeapon.getName());
        System.out.println("║     " + currentWeapon.toString());
        System.out.println("║   Inventory: " + inventory.getSize() + "/" + inventory.getCapacity() + " items");
        if (damageBoostActive > 0) {
            System.out.println("║  Active Boost: +" + damageBoostActive + " damage next attack");
        }
        System.out.println("╚" + "═".repeat(35));
    }

    public int attack(Monster target){
        System.out.println(getName() + "'s turn to attack!");

        if (currentWeapon.isOutOfAmmo()) currentWeapon = new WoodenStick();

        int weaponDamage = currentWeapon.attack(target);
        if(weaponDamage == 0){
            return 0;
        }

        int totalDamage = weaponDamage;
        if(damageBoostActive > 0) {
            System.out.println(" Damage boost activated! +" + damageBoostActive + " damage!");
            totalDamage += damageBoostActive;
            damageBoostActive = 0 ;   // Reset after use
        }

        System.out.println(" Total damage: " + totalDamage);
        target.takeDamage(totalDamage);

        if(currentWeapon.isBroken()){
            System.out.println("  Weapon broke! Switching to Wooden Stick...");
            currentWeapon = new WoodenStick();
        }

        return totalDamage;
    }

    public void useSpecificItem(Item item) {
        List<Item> allItems = inventory.getAllItems();
        int index = allItems.indexOf(item);
        if (index == -1) {
            System.out.println(" Item no longer available!");
            return;
        }
        useItem(index);
    }

    public void gainExperience(int amount){
        experience += amount;
        System.out.println(" Gained " + amount + " XP!");
        if (experience >= 100 * level){
            levelUp();
        }
    }
    public void resetWeaponCombo() {
        currentWeapon.resetCombo();
    }
    public void restockArrows(){
        currentWeapon.restock();
    }

    public void levelUp() {
        level++;
        int oldMax = getMaxHealth();
        int newMax = oldMax + 20;
        setMaxHealth(newMax);   // correctly raises both cap and current HP

        System.out.println("\n      LEVEL UP!       ");
        System.out.println("You are now level " + level + "!");
        System.out.println("Max HP: " + oldMax + " → " + newMax);
    }
}
