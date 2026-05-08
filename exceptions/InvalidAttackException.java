package game.exceptions;


public class InvalidAttackException extends RuntimeException {

    public enum Reason {
        TARGET_FLYING,
        TARGET_ALREADY_DEAD,
        TARGET_IMMUNE,
        ATTACKER_STUNNED
    }

    private final Reason reason;
    private final String attackerName;
    private final String targetName;

    public InvalidAttackException(Reason reason, String attackerName, String targetName) {
        super(buildMessage(reason, attackerName, targetName));
        this.reason = reason;
        this.attackerName = attackerName;
        this.targetName = targetName;
    }

    private static String buildMessage(Reason reason, String attacker, String target) {
        return switch (reason) {
            case TARGET_FLYING       -> attacker + " cannot hit " + target + " — it is flying too high!";
            case TARGET_ALREADY_DEAD -> attacker + " cannot attack " + target + " — it is already defeated!";
            case TARGET_IMMUNE       -> target + " is temporarily immune to attacks!";
            case ATTACKER_STUNNED    -> attacker + " is stunned and cannot attack this turn!";
        };
    }

    public Reason getReason()      { return reason; }
    public String getAttackerName(){ return attackerName; }
    public String getTargetName()  { return targetName; }
}
