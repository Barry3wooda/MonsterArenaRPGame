package game.exceptions;

public class InventoryFullException extends Exception{
    private final int capacity;

    public InventoryFullException(int capacity){
        super("Inventory is full! Maximum capacity: " + capacity + " items");
        this.capacity = capacity;
    }

    public int getCapacity(){
        return capacity;
    }
}
