package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * This parameter indicates the new status of the group. For message type NG, it contains one of the following values: B: Post session C: Consultation Start F: Consultation End I: Prohibited M: Mini-batch N: Market Operation Center Intervention O: Opening P: Pre-opening S: Continuous Trading Session Z: Interrupted
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GroupState {

    /**
     * Post Session
     */
    POST_SESSION('B', "Post Session"),

    /**
     * Consultation Start
     */
    CONSULTATION_START('C', "Consultation Start"),

    /**
     * Consultation End
     */
    CONSULTATION_END('F', "Consultation End"),

    /**
     * Prohibited
     */
    PROHIBITED('I', "Prohibited"),

    /**
     * Mini Batch
     */
    MINI_BATCH('M', "Mini Batch"),

    /**
     * Market Operation Center Intervention
     */
    MARKET_OPERATION_CENTER_INTERVENTION('N', "Market Operation Center Intervention"),

    /**
     * Opening
     */
    OPENING('O', "Opening"),

    /**
     * Pre Opening
     */
    PRE_OPENING('P', "Pre Opening"),

    /**
     * Continuous Trading Session
     */
    CONTINUOUS_TRADING_SESSION('S', "Continuous Trading Session"),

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
            case 'B' -> Optional.of(POST_SESSION);
            case 'C' -> Optional.of(CONSULTATION_START);
            case 'F' -> Optional.of(CONSULTATION_END);
            case 'I' -> Optional.of(PROHIBITED);
            case 'M' -> Optional.of(MINI_BATCH);
            case 'N' -> Optional.of(MARKET_OPERATION_CENTER_INTERVENTION);
            case 'O' -> Optional.of(OPENING);
            case 'P' -> Optional.of(PRE_OPENING);
            case 'S' -> Optional.of(CONTINUOUS_TRADING_SESSION);
            case 'Z' -> Optional.of(INTERRUPTED);
            default -> Optional.empty();
        };
    }
}
