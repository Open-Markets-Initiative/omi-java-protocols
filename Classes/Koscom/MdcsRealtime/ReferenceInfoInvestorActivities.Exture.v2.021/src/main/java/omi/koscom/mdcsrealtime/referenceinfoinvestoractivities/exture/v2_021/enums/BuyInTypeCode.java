package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.enums;

import java.util.Optional;

/**
 * Buy-in Type Code 1: Regular Buy-in 2: Same day Buy-in.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BuyInTypeCode {

    /**
     * Regular Buy In
     */
    REGULAR_BUY_IN('1', "Regular Buy In"),

    /**
     * Same Day Buy In
     */
    SAME_DAY_BUY_IN('2', "Same Day Buy In");

    private final char wire;

    private final String description;

    BuyInTypeCode(char wire, String description) {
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
    public static Optional<BuyInTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(REGULAR_BUY_IN);
            case '2' -> Optional.of(SAME_DAY_BUY_IN);
            default -> Optional.empty();
        };
    }
}
