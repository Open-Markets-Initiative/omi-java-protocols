package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums;

/**
 * Retail Interest Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RetailInterestIndicator {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * On Bid Quote
     */
    ON_BID_QUOTE('A'),

    /**
     * On Ask Quote
     */
    ON_ASK_QUOTE('B'),

    /**
     * On both Bid and Ask Quote
     */
    ON_BOTH_BID_AND_ASK_QUOTE('C');

    private static final RetailInterestIndicator[] BY_WIRE = new RetailInterestIndicator[256];

    static {
        for (RetailInterestIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RetailInterestIndicator(char wire) {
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
    public static RetailInterestIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
