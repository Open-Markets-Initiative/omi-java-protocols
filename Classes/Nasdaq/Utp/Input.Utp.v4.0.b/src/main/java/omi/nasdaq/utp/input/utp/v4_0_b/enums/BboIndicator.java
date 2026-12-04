package omi.nasdaq.utp.input.utp.v4_0_b.enums;

import java.util.Optional;

/**
 * FINRA BBO Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BboIndicator {

    /**
     * No Finra Bbo Change
     */
    NO_FINRA_BBO_CHANGE('A', "No Finra Bbo Change"),

    /**
     * No Finra Bbo Exists
     */
    NO_FINRA_BBO_EXISTS('B', "No Finra Bbo Exists");

    private final char wire;

    private final String description;

    BboIndicator(char wire, String description) {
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
    public static Optional<BboIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(NO_FINRA_BBO_CHANGE);
            case 'B' -> Optional.of(NO_FINRA_BBO_EXISTS);
            default -> Optional.empty();
        };
    }
}
