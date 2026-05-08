package game.items;
import game.entities.Entity;

public abstract class Item {
    private final String name;
    private final String description;
    private final boolean consumable;
    private boolean usedUp;

    public Item(String name , String description , boolean consumable){
        this.name = name;
        this.description = description;
        this.consumable = consumable;
        this.usedUp = false;
    }

    public String getName(){
        return name;
    }
    public String getDescription(){
        return description;
    }
    public boolean isConsumable(){
        return consumable;
    }
    public boolean isUsedUp(){
        return usedUp;
    }
    public void markAsUsed(){
        if (consumable){
            usedUp = true;
            System.out.println(name + " has been consumed.");
        }
    }
    public abstract void applyEffect(Entity target);

    public abstract boolean canUseInCombat();

    public abstract boolean canUseOutOfCombat();

    public final void use(Entity target){
        if(usedUp){
            System.out.println(" " + name + " has already been used!");
            return;
        }

        System.out.println(" Using " + name + "...");
        applyEffect(target);
        markAsUsed();
    }
    @Override
    public String toString(){
        String status = usedUp ? " (USED)" : "";
        return name + " - " + description + status;
    }

}
