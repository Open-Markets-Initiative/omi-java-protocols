package omi.nasdaq.utp.snapshot.utp.v5_0.enums;

import java.util.Optional;

/**
 * Retail Interest Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RetailInterestIndicator {

    /**
     * Retail Interest Not Applicable
     */
    RETAIL_INTEREST_NOT_APPLICABLE(' ', "Retail Interest Not Applicable"),

    /**
     * Retail Interest On Bid Quote
     */
    RETAIL_INTEREST_ON_BID_QUOTE('A', "Retail Interest On Bid Quote"),

    /**
     * Retail Interest On Ask Quote
     */
    RETAIL_INTEREST_ON_ASK_QUOTE('B', "Retail Interest On Ask Quote"),

    /**
     * Retail Interest On Both Bid And Ask Quote
     */
    RETAIL_INTEREST_ON_BOTH_BID_AND_ASK_QUOTE('C', "Retail Interest On Both Bid And Ask Quote");

    private final char wire;

    private final String description;

    RetailInterestIndicator(char wire, String description) {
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
    public static Optional<RetailInterestIndicator> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(RETAIL_INTEREST_NOT_APPLICABLE);
            case 'A' -> Optional.of(RETAIL_INTEREST_ON_BID_QUOTE);
            case 'B' -> Optional.of(RETAIL_INTEREST_ON_ASK_QUOTE);
            case 'C' -> Optional.of(RETAIL_INTEREST_ON_BOTH_BID_AND_ASK_QUOTE);
            default -> Optional.empty();
        };
    }
}
