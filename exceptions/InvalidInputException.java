package game.exceptions;


public class InvalidInputException extends Exception {

    private final String rawInput;
    private final int min;
    private final int max;

    public InvalidInputException(String rawInput, int min, int max) {
        super("Invalid input \"" + rawInput + "\". Expected a number between " + min + " and " + max + ".");
        this.rawInput = rawInput;
        this.min = min;
        this.max = max;
    }

    public String getRawInput() { return rawInput; }
    public int getMin()         { return min; }
    public int getMax()         { return max; }
}
