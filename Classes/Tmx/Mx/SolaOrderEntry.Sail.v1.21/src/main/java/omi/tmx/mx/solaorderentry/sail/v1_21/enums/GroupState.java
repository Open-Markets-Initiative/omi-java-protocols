package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Indicates the new status of the group. For message type NG, it contains one of the following values: • C = Consultation Start • E = No Cancel Period • P = Pre-opening • O = Opening • S = Continuous Trading Session • F = Consultation End • N = MOD Intervention • M = Mini-Batch • B = Post-Session • I = Prohibited • Z = Interrupted
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GroupState {

    /**
     * Consultation Start
     */
    CONSULTATION_START('C', "Consultation Start"),

    /**
     * No Cancel Period
     */
    NO_CANCEL_PERIOD('E', "No Cancel Period"),

    /**
     * Pre Opening
     */
    PRE_OPENING('P', "Pre Opening"),

    /**
     * Opening
     */
    OPENING('O', "Opening"),

    /**
     * Continuous Trading Session
     */
    CONTINUOUS_TRADING_SESSION('S', "Continuous Trading Session"),

    /**
     * Consultation End
     */
    CONSULTATION_END('F', "Consultation End"),

    /**
     * Mod Intervention
     */
    MOD_INTERVENTION('N', "Mod Intervention"),

    /**
     * Mini Batch
     */
    MINI_BATCH('M', "Mini Batch"),

    /**
     * Post Session
     */
    POST_SESSION('B', "Post Session"),

    /**
     * Prohibited
     */
    PROHIBITED('I', "Prohibited"),

    /**
     * Interrupted
     */
    INTERRUPTED('Z', "Interrupted");

    private final char wire;

    private final String description;

    GroupState(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<GroupState> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CONSULTATION_START);
            case 'E' -> Optional.of(NO_CANCEL_PERIOD);
            case 'P' -> Optional.of(PRE_OPENING);
            case 'O' -> Optional.of(OPENING);
            case 'S' -> Optional.of(CONTINUOUS_TRADING_SESSION);
            case 'F' -> Optional.of(CONSULTATION_END);
            case 'N' -> Optional.of(MOD_INTERVENTION);
            case 'M' -> Optional.of(MINI_BATCH);
            case 'B' -> Optional.of(POST_SESSION);
            case 'I' -> Optional.of(PROHIBITED);
            case 'Z' -> Optional.of(INTERRUPTED);
            default -> Optional.empty();
        };
    }
}
