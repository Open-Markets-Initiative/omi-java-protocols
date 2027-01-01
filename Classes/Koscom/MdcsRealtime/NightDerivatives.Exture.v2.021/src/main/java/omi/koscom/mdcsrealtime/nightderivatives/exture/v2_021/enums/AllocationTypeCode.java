package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Bid_Upper Limit 2: Bid_Lower Limit 3: Ask_Upper Limit 4: Ask_Lower Limit.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllocationTypeCode {

    /**
     * Bid Upper Limit
     */
    BID_UPPER_LIMIT('1', "Bid Upper Limit"),

    /**
     * Bid Lower Limit
     */
    BID_LOWER_LIMIT('2', "Bid Lower Limit"),

    /**
     * Ask Upper Limit
     */
    ASK_UPPER_LIMIT('3', "Ask Upper Limit"),

    /**
     * Ask Lower Limit
     */
    ASK_LOWER_LIMIT('4', "Ask Lower Limit");

    private final char wire;

    private final String description;

    AllocationTypeCode(char wire, String description) {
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
    public static Optional<AllocationTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(BID_UPPER_LIMIT);
            case '2' -> Optional.of(BID_LOWER_LIMIT);
            case '3' -> Optional.of(ASK_UPPER_LIMIT);
            case '4' -> Optional.of(ASK_LOWER_LIMIT);
            default -> Optional.empty();
        };
    }
}
