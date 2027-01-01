package omi.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.enums;

import java.util.Optional;

/**
 * 1st character: MTP Modifier
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MtpModifier {

    /**
     * Cancel Newest
     */
    CANCEL_NEWEST('N', "Cancel Newest"),

    /**
     * Cancel Oldest
     */
    CANCEL_OLDEST('O', "Cancel Oldest"),

    /**
     * Cancel Both
     */
    CANCEL_BOTH('B', "Cancel Both"),

    /**
     * Cancel Smallest
     */
    CANCEL_SMALLEST('S', "Cancel Smallest"),

    /**
     * Decrement larger / Cancel Smaller
     */
    DECREMENT_LARGER_CANCEL_SMALLER('D', "Decrement larger / Cancel Smaller"),

    /**
     * Same as D above, but only decrement LeavesQty. Do not restate OrderQty.
     */
    DECREMENT_LARGER_CANCEL_SMALLER_LEAVES_QTY_ONLY('d', "Same as D above, but only decrement LeavesQty. Do not restate OrderQty.");

    private final char wire;

    private final String description;

    MtpModifier(char wire, String description) {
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
    public static Optional<MtpModifier> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(CANCEL_NEWEST);
            case 'O' -> Optional.of(CANCEL_OLDEST);
            case 'B' -> Optional.of(CANCEL_BOTH);
            case 'S' -> Optional.of(CANCEL_SMALLEST);
            case 'D' -> Optional.of(DECREMENT_LARGER_CANCEL_SMALLER);
            case 'd' -> Optional.of(DECREMENT_LARGER_CANCEL_SMALLER_LEAVES_QTY_ONLY);
            default -> Optional.empty();
        };
    }
}
