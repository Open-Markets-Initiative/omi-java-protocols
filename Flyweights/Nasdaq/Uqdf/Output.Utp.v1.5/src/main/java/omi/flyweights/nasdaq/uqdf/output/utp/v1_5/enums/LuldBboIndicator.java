package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums;

/**
 * LULD BBO Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldBboIndicator {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Bid Price above Upper Limit Price Band
     */
    BID_PRICE_ABOVE_UPPER_LIMIT_PRICE_BAND('A'),

    /**
     * Ask Price below Lower Limit Price Band
     */
    ASK_PRICE_BELOW_LOWER_LIMIT_PRICE_BAND('B'),

    /**
     * Bid and Ask outside price band
     */
    BID_AND_ASK_OUTSIDE_PRICE_BAND('C');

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
