package game.utils;

import game.items.Item;
import game.exceptions.InventoryFullException;
import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private final List<Item> items;
    private final int capacity;

    public Inventory(int capacity) {
        this.capacity = capacity;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) throws InventoryFullException{
        if(items.size() >= capacity){
            throw new InventoryFullException(capacity);
        }
        items.add(item);
        System.out.println(" Added " + item.getName() + " to inventory");
    }

    public void removeItem(Item item){
        items.remove(item);
        System.out.println(" Removed " + item.getName() + " from inventory");
    }

    public Item getItem(int index){
        if(index >= 0 && index < items.size()) {
            return items.get(index);
            }
        return null;
        }

    public boolean hasItem(Item item){
        return items.contains(item);
    }

    public int getSize(){
        return items.size();
    }

    public int getCapacity(){
        return capacity;
    }

    public boolean isFull(){
        return items.size() >= capacity;
    }

    public boolean isEmpty(){
        return items.isEmpty();
    }

    public List<Item> getAllItems(){
        return new ArrayList<>(items);
    }

    public <T extends Item> List<T> getItemsOfType(Class<T> itemType){
        List<T> result = new ArrayList<>();
        for( Item item : items){
            if(itemType.isInstance(item) && !item.isUsedUp()){
                result.add(itemType.cast(item));
            }
        }
        return result;
    }

    public List<Item> getUsableItems(){
        List<Item> usable = new ArrayList<>();
        for (Item item : items){
            if(!item.isUsedUp() && item.canUseInCombat()){
                usable.add(item);
            }
        }
        return usable;
    }
    public void display() {
        System.out.println("\n╔═══ INVENTORY (" + items.size() + "/" + capacity + ") ═══");
        if (items.isEmpty()) {
            System.out.println("║  (Empty)");
        } else {
            for (int i = 0; i < items.size(); i++) {
                Item item = items.get(i);
                String usable = item.canUseInCombat() ? "✓" : "✗";
                System.out.println("║  " + (i + 1) + ". [" + usable + "] " + item);
            }
        }
        System.out.println("╚" + "═".repeat(30));
    }
}
