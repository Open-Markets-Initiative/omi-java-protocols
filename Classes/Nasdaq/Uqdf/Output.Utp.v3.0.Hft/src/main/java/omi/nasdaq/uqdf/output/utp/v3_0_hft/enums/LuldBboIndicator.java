package omi.nasdaq.uqdf.output.utp.v3_0_hft.enums;

import java.util.Optional;

/**
 * LULD BBO Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldBboIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' ', "Limit Up Limit Down Not Applicable"),

    /**
     * Bid Price Above Upper Limit Price Band Bid Is Non Executable
     */
    BID_PRICE_ABOVE_UPPER_LIMIT_PRICE_BAND_BID_IS_NON_EXECUTABLE('A', "Bid Price Above Upper Limit Price Band Bid Is Non Executable"),

    /**
     * Ask Price Below Lower Limit Price Band Ask Is Non Executable
     */
    ASK_PRICE_BELOW_LOWER_LIMIT_PRICE_BAND_ASK_IS_NON_EXECUTABLE('B', "Ask Price Below Lower Limit Price Band Ask Is Non Executable"),

    /**
     * Bid And Ask Outside Price Band Not Executable
     */
    BID_AND_ASK_OUTSIDE_PRICE_BAND_NOT_EXECUTABLE('C', "Bid And Ask Outside Price Band Not Executable");

    private final char wire;

    private final String description;

    LuldBboIndicator(char wire, String description) {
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
    public static Optional<LuldBboIndicator> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE);
            case 'A' -> Optional.of(BID_PRICE_ABOVE_UPPER_LIMIT_PRICE_BAND_BID_IS_NON_EXECUTABLE);
            case 'B' -> Optional.of(ASK_PRICE_BELOW_LOWER_LIMIT_PRICE_BAND_ASK_IS_NON_EXECUTABLE);
            case 'C' -> Optional.of(BID_AND_ASK_OUTSIDE_PRICE_BAND_NOT_EXECUTABLE);
            default -> Optional.empty();
        };
    }
}
