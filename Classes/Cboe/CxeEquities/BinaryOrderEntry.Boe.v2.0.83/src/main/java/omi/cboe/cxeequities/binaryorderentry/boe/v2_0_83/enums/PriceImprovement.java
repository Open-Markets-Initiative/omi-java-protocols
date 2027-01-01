package omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums;

import java.util.Optional;

/**
 * 3rd character: price improvement for Cboe Periodic Auction Book (BP, BL and BM) limit orders only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceImprovement {

    /**
     * None (implied if 3rd char is not specified)
     */
    NONE('N', "None (implied if 3rd char is not specified)"),

    /**
     * Limit (1-tick inside the limit price)
     */
    LIMIT('L', "Limit (1-tick inside the limit price)"),

    /**
     * Far-touch (least aggressive of 1-tick inside the EBBO far-touch or limit price)
     */
    FAR_TOUCH('T', "Far-touch (least aggressive of 1-tick inside the EBBO far-touch or limit price)"),

    /**
     * Both (least aggressive of 1-tick inside far-touch or 1-tick inside limit)
     */
    BOTH('B', "Both (least aggressive of 1-tick inside far-touch or 1-tick inside limit)");

    private final char wire;

    private final String description;

    PriceImprovement(char wire, String description) {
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
    public static Optional<PriceImprovement> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NONE);
            case 'L' -> Optional.of(LIMIT);
            case 'T' -> Optional.of(FAR_TOUCH);
            case 'B' -> Optional.of(BOTH);
            default -> Optional.empty();
        };
    }
}
