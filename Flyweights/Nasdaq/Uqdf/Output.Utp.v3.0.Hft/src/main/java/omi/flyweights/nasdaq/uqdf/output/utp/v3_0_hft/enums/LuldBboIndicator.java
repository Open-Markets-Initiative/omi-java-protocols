package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * LULD BBO Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldBboIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' '),

    /**
     * Bid Price Above Upper Limit Price Band Bid Is Non Executable
     */
    BID_PRICE_ABOVE_UPPER_LIMIT_PRICE_BAND_BID_IS_NON_EXECUTABLE('A'),

    /**
     * Ask Price Below Lower Limit Price Band Ask Is Non Executable
     */
    ASK_PRICE_BELOW_LOWER_LIMIT_PRICE_BAND_ASK_IS_NON_EXECUTABLE('B'),

    /**
     * Bid And Ask Outside Price Band Not Executable
     */
    BID_AND_ASK_OUTSIDE_PRICE_BAND_NOT_EXECUTABLE('C');

    private static final LuldBboIndicator[] BY_WIRE = new LuldBboIndicator[256];

    static {
        for (LuldBboIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LuldBboIndicator(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LuldBboIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
