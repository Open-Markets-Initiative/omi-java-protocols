package omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.enums;

import java.util.Optional;

/**
 * Indicates Which Side Initiated The Trade Correction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InitiatedBy {

    /**
     * Buy Side
     */
    BUY_SIDE('B', "Buy Side"),

    /**
     * Sell Side
     */
    SELL_SIDE('S', "Sell Side"),

    /**
     * Both Sides
     */
    BOTH_SIDES('C', "Both Sides");

    private final char wire;

    private final String description;

    InitiatedBy(char wire, String description) {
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
    public static Optional<InitiatedBy> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BUY_SIDE);
            case 'S' -> Optional.of(SELL_SIDE);
            case 'C' -> Optional.of(BOTH_SIDES);
            default -> Optional.empty();
        };
    }
}
